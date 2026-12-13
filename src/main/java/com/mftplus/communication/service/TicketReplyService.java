package com.mftplus.communication.service;

import com.mftplus.communication.exception.TicketReplyNotFoundException;
import com.mftplus.communication.model.TicketReply;
import com.mftplus.communication.repository.TicketReplyRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TicketReplyService {

    // ریپازیتوری دسترسی به داده‌های پاسخ تیکت
    private final TicketReplyRepository ticketReplyRepository;

    // سازنده صریح برای تزریق ریپازیتوری (Constructor Injection)
    public TicketReplyService(TicketReplyRepository ticketReplyRepository) {
        this.ticketReplyRepository = ticketReplyRepository;
    }

    // ذخیره پاسخ تیکت
    public TicketReply save(TicketReply ticketReply) {
        return ticketReplyRepository.save(ticketReply);
    }

    // دریافت همه پاسخ‌های ثبت‌شده
    public List<TicketReply> findAll() {
        return ticketReplyRepository.findAll();
    }

    // دریافت یک پاسخ با شناسه؛ در صورت عدم وجود، خطای اختصاصی داده شود
    public TicketReply findById(UUID id) {
        return ticketReplyRepository.findById(id)
                .orElseThrow(() -> new TicketReplyNotFoundException(id));
    }

    // دریافت پاسخ‌های یک تیکت مرتب‌شده بر اساس زمان ارسال صعودی
    public List<TicketReply> findByTicket_IdOrderByRepliedAtAsc(UUID ticketId) {
        return ticketReplyRepository.findByTicket_IdOrderByRepliedAtAsc(ticketId);
    }

    // دریافت پاسخ‌های ارسال‌شده توسط یک کاربر مشخص
    public List<TicketReply> findBySenderUserId(UUID senderUserId) {
        return ticketReplyRepository.findBySenderUserId(senderUserId);
    }

    // حذف پاسخ تیکت با شناسه
    public void deleteById(UUID id) {
        if (!ticketReplyRepository.existsById(id)) {
            throw new TicketReplyNotFoundException(id);
        }
        ticketReplyRepository.deleteById(id);
    }
}
