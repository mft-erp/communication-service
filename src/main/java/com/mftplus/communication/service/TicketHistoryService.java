package com.mftplus.communication.service;

import com.mftplus.communication.dto.request.TicketHistoryRequest;
import com.mftplus.communication.dto.response.TicketHistoryResponse;
import com.mftplus.communication.exception.TicketHistoryNotFoundException;
import com.mftplus.communication.exception.TicketNotFoundException;
import com.mftplus.communication.mapper.TicketHistoryMapper;
import com.mftplus.communication.model.Ticket;
import com.mftplus.communication.model.TicketHistory;
import com.mftplus.communication.repository.TicketHistoryRepository;
import com.mftplus.communication.repository.TicketRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت تاریخچه و رخدادهای تیکت در سامانه ارتباطات.
 *
 * <p>این سرویس مسئولیت ثبت تغییرات، رویدادها، ارجاعات و تغییر وضعیت‌های تیکت‌ها را
 * به همراه ارائه سوابق جهت شفافیت و پیگیری بر عهده دارد.</p>
 */
@Slf4j
@Service
@Transactional
public class TicketHistoryService {

    private final TicketHistoryRepository ticketHistoryRepository;
    private final TicketRepository ticketRepository;
    private final TicketHistoryMapper ticketHistoryMapper;

    /**
     * سازنده جهت تزریق وابستگی‌ها (Constructor Injection).
     */
    public TicketHistoryService(TicketHistoryRepository ticketHistoryRepository,
                                TicketRepository ticketRepository,
                                TicketHistoryMapper ticketHistoryMapper) {
        this.ticketHistoryRepository = ticketHistoryRepository;
        this.ticketRepository = ticketRepository;
        this.ticketHistoryMapper = ticketHistoryMapper;
    }

    /**
     * ثبت یک رویداد جدید در تاریخچه تیکت از طریق DTO درخواست.
     *
     * @param request اطلاعات درخواست ثبت سابقه
     * @return سابقه ثبت‌شده در قالب پاسخ API
     */
    public TicketHistoryResponse recordHistory(TicketHistoryRequest request) {
        log.info("Recording ticket history for ticketId: {}, action: {}", request.ticketId(), request.action());

        Ticket ticket = getTicketEntity(request.ticketId());
        TicketHistory ticketHistory = ticketHistoryMapper.toEntity(request);

        ticketHistory.setTicket(ticket);
        ticketHistory.setOccurredAt(Instant.now());

        TicketHistory saved = ticketHistoryRepository.save(ticketHistory);
        return ticketHistoryMapper.toDto(saved);
    }

    /**
     * متد کمکی برای ثبت مستقیم رویداد از داخل سایر سرویس‌ها (مانند TicketService هنگام تغییر وضعیت).
     *
     * @param ticket تیکت مربوطه
     * @param actorUserId شناسه کاربر اقدام‌کننده
     * @param action عنوان عملیات
     * @param details جزئیات و شرح عملیات
     */
    public void logAction(Ticket ticket, UUID actorUserId, String action, String details) {
        log.info("Logging action '{}' for ticketId: {} by actor: {}", action, ticket.getId(), actorUserId);

        TicketHistory history = TicketHistory.builder()
                .ticket(ticket)
                .actorUserId(actorUserId)
                .action(action)
                .description(details)
                .occurredAt(Instant.now())
                .build();

        ticketHistoryRepository.save(history);
    }

    /**
     * دریافت یک سابقه بر اساس شناسه آن.
     *
     * @param id شناسه سابقه
     * @return اطلاعات سابقه تاریخچه
     */
    @Transactional(readOnly = true)
    public TicketHistoryResponse findById(UUID id) {
        log.info("Fetching ticket history with id: {}", id);
        return ticketHistoryRepository.findById(id)
                .map(ticketHistoryMapper::toDto)
                .orElseThrow(() -> new TicketHistoryNotFoundException(id));
    }

    /**
     * دریافت تمامی سوابق یک تیکت به ترتیب زمانی از گذشته به حال.
     [12/30/2026 5:59 PM] Amin: *
     * @param ticketId شناسه تیکت
     * @return لیست تاریخچه‌های تیکت
     */
    @Transactional(readOnly = true)
    public List<TicketHistoryResponse> findByTicketId(UUID ticketId) {
        log.info("Fetching all history records for ticketId: {}", ticketId);
        // بررسی وجود تیکت جهت جلوگیری از واکشی برای تیکت نامعتبر
        if (!ticketRepository.existsById(ticketId)) {
            throw new TicketNotFoundException(ticketId);
        }

        List<TicketHistory> histories = ticketHistoryRepository.findAllByTicket_IdOrderByOccurredAtAsc(ticketId);
        return ticketHistoryMapper.toResponseList(histories);
    }

    /**
     * دریافت آخرین سابقه ثبت‌شده برای یک تیکت.
     *
     * @param ticketId شناسه تیکت
     * @return آخرین سابقه ثبت‌شده
     */
    @Transactional(readOnly = true)
    public TicketHistoryResponse findLatestByTicketId(UUID ticketId) {
        log.info("Fetching latest history record for ticketId: {}", ticketId);
        return ticketHistoryRepository.findFirstByTicket_IdOrderByOccurredAtDesc(ticketId)
                .map(ticketHistoryMapper::toDto)
                .orElseThrow(() -> new TicketHistoryNotFoundException("No history found for ticket with id: " + ticketId));
    }

    /**
     * دریافت کلیه سوابق عملیاتی که توسط یک کاربر خاص ثبت شده است.
     *
     * @param actorUserId شناسه کاربر
     * @return لیست سوابق ثبت‌شده توسط کاربر
     */
    @Transactional(readOnly = true)
    public List<TicketHistoryResponse> findByActorUserId(UUID actorUserId) {
        log.info("Fetching ticket histories performed by actorUserId: {}", actorUserId);
        List<TicketHistory> histories = ticketHistoryRepository.findByActorUserId(actorUserId);
        return ticketHistoryMapper.toResponseList(histories);
    }

    // region Private Helper Methods

    /**
     * متد کمکی برای واکشی تیکت یا پرتاب استثنا.
     */
    private Ticket getTicketEntity(UUID ticketId) {
        return ticketRepository.findById(ticketId)
                .orElseThrow(() -> new TicketNotFoundException(ticketId));
    }

    // endregion
}