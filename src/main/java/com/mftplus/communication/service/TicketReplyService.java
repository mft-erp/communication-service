package com.mftplus.communication.service;

import com.mftplus.communication.dto.request.TicketReplyRequest;
import com.mftplus.communication.dto.response.TicketReplyResponse;
import com.mftplus.communication.exception.TicketNotFoundException;
import com.mftplus.communication.exception.TicketReplyNotFoundException;
import com.mftplus.communication.mapper.TicketReplyMapper;
import com.mftplus.communication.model.Ticket;
import com.mftplus.communication.model.TicketReply;
import com.mftplus.communication.repository.TicketReplyRepository;
import com.mftplus.communication.repository.TicketRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * سرویس مدیریت پاسخ‌های تیکت (Ticket Replies).
 *
 * <p>این سرویس عملیات ثبت، دریافت، حذف نرم و شمارش پاسخ‌های مرتبط با تیکت‌ها را
 * طبق استانداردهای پروژه مدیریت می‌کند.</p>
 *
 * @author communication-team
 * @since 1.0.0
 */
@Slf4j
@Service
@Transactional
public class TicketReplyService {

    private final TicketReplyRepository ticketReplyRepository;
    private final TicketRepository ticketRepository;
    private final TicketReplyMapper ticketReplyMapper;

    /**
     * تزریق وابستگی‌ها از طریق سازنده (Constructor Injection).
     *
     * @param ticketReplyRepository ریپازیتوری پاسخ‌های تیکت
     * @param ticketRepository ریپازیتوری تیکت‌ها
     * @param ticketReplyMapper مپر تبدیل موجودیت و DTO
     */
    public TicketReplyService(TicketReplyRepository ticketReplyRepository,
                              TicketRepository ticketRepository,
                              TicketReplyMapper ticketReplyMapper) {
        this.ticketReplyRepository = ticketReplyRepository;
        this.ticketRepository = ticketRepository;
        this.ticketReplyMapper = ticketReplyMapper;
    }

    /**
     * ثبت یک پاسخ جدید برای تیکت.
     *
     * @param request اطلاعات درخواست ثبت پاسخ
     * @return خروجی پاسخ ثبت‌شده
     * @throws TicketNotFoundException در صورت عدم یافتن تیکت مرجع
     */
    public TicketReplyResponse create(TicketReplyRequest request) {
        log.info("Creating ticket reply for ticket id: {} by user: {}", request.ticketId(), request.senderUserId());

        // واکشی تیکت مربوطه جهت انتساب به پاسخ
        Ticket ticket = ticketRepository.findById(request.ticketId())
                .filter(t -> !Boolean.TRUE.equals(t.isDeleted()))
                .orElseThrow(() -> new TicketNotFoundException(request.ticketId()));

        // تبدیل DTO به Entity
        TicketReply ticketReply = ticketReplyMapper.toEntity(request);
        ticketReply.setTicket(ticket);
        ticketReply.setRepliedAt(Instant.now());

        TicketReply savedReply = ticketReplyRepository.save(ticketReply);
        log.info("Ticket reply created successfully with id: {}", savedReply.getId());

        return ticketReplyMapper.toDto(savedReply);
    }

    /**
     * دریافت یک پاسخ بر اساس شناسه یکتا.
     *
     * @param id شناسه پاسخ تیکت
     * @return جزئیات پاسخ تیکت
     * @throws TicketReplyNotFoundException در صورت عدم وجود شناسه
     */
    @Transactional(readOnly = true)
    public TicketReplyResponse getById(UUID id) {
        log.debug("Fetching ticket reply by id: {}", id);
        TicketReply ticketReply = getReplyEntity(id);
        return ticketReplyMapper.toDto(ticketReply);
    }

    /**
     * دریافت لیست تمام پاسخ‌های یک تیکت بر اساس ترتیب زمانی صعودی.
     *
     * @param ticketId شناسه تیکت
     * @return لیست پاسخ‌های مرتب‌شده تیکت
     */
    @Transactional(readOnly = true)
    public List<TicketReplyResponse> getAllByTicketId(UUID ticketId) {
        log.debug("Fetching all replies for ticket id: {} ordered by repliedAt ASC", ticketId);
        List<TicketReply> replies = ticketReplyRepository.findAllByTicket_IdOrderByRepliedAtAsc(ticketId);
        return ticketReplyMapper.toResponseList(replies);
    }
     /**
     * دریافت آخرین پاسخ ثبت‌شده روی یک تیکت در قالب Optional.
     *
     * @param ticketId شناسه تیکت
     * @return اطلاعات آخرین پاسخ در صورت وجود
     */
    @Transactional(readOnly = true)
    public Optional<TicketReplyResponse> getLatestReplyByTicketId(UUID ticketId) {
        log.debug("Fetching latest reply for ticket id: {}", ticketId);
        return ticketReplyRepository.findFirstByTicket_IdOrderByRepliedAtDesc(ticketId)
                .map(ticketReplyMapper::toDto);
    }

    /**
     * دریافت تمام پاسخ‌های ثبت‌شده توسط یک کاربر خاص.
     *
     * @param senderUserId شناسه کاربر ارسال‌کننده
     * @return لیست پاسخ‌های کاربر
     */
    @Transactional(readOnly = true)
    public List<TicketReplyResponse> getRepliesBySenderUserId(UUID senderUserId) {
        log.debug("Fetching replies sent by user id: {}", senderUserId);
        List<TicketReply> replies = ticketReplyRepository.findBySenderUserId(senderUserId);
        return ticketReplyMapper.toResponseList(replies);
    }

    /**
     * شمارش تعداد کل پاسخ‌های ثبت‌شده برای یک تیکت.
     *
     * @param ticketId شناسه تیکت
     * @return تعداد پاسخ‌ها
     */
    @Transactional(readOnly = true)
    public long countRepliesByTicketId(UUID ticketId) {
        log.debug("Counting replies for ticket id: {}", ticketId);
        return ticketReplyRepository.countByTicket_Id(ticketId);
    }

    /**
     * حذف نرم (Soft Delete) پاسخ تیکت بر اساس شناسه.
     *
     * @param id شناسه پاسخ تیکت
     * @throws TicketReplyNotFoundException در صورت عدم یافتن پاسخ
     */
    public void delete(UUID id) {
        log.info("Soft deleting ticket reply with id: {}", id);
        TicketReply ticketReply = getReplyEntity(id);

        ticketReply.setDeleted(true);
        ticketReply.setDeletedAt(Instant.now());

        ticketReplyRepository.save(ticketReply);
        log.info("Ticket reply soft deleted successfully: {}", id);
    }

    /**
     * متد کمکی برای واکشی موجودیت فعال پاسخ و بررسی وجود آن.
     *
     * @param id شناسه پاسخ تیکت
     * @return موجودیت یافت‌شده
     * @throws TicketReplyNotFoundException در صورت نبود رکورد یا حذف منطقی
     */
    private TicketReply getReplyEntity(UUID id) {
        return ticketReplyRepository.findById(id)
                .filter(reply -> !Boolean.TRUE.equals(reply.isDeleted()))
                .orElseThrow(() -> new TicketReplyNotFoundException(id));
    }
}