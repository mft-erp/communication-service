package com.mftplus.communication.service;

import com.mftplus.communication.exception.TicketHistoryNotFoundException;
import com.mftplus.communication.model.TicketHistory;
import com.mftplus.communication.repository.TicketHistoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TicketHistoryService {

    // ریپازیتوری برای دسترسی به اطلاعات تاریخچه تیکت در دیتابیس
    private final TicketHistoryRepository ticketHistoryRepository;

    // سازنده برای تزریق ریپازیتوری به سرویس
    public TicketHistoryService(TicketHistoryRepository ticketHistoryRepository) {
        this.ticketHistoryRepository = ticketHistoryRepository;
    }

    // ذخیره یک رکورد تاریخچه
    public TicketHistory save(TicketHistory ticketHistory) {
        return ticketHistoryRepository.save(ticketHistory);
    }

    // دریافت تمام رکوردهای تاریخچه
    public List<TicketHistory> findAll() {
        return ticketHistoryRepository.findAll();
    }

    // دریافت یک رکورد تاریخچه بر اساس شناسه
    public TicketHistory findById(UUID id) {
        return ticketHistoryRepository.findById(id)
                .orElseThrow(() -> new TicketHistoryNotFoundException(id));
    }

    // دریافت تاریخچه یک تیکت بر اساس زمان وقوع، از قدیمی به جدید
    public List<TicketHistory> findAllByTicket_IdOrderByOccurredAtAsc(UUID ticketId) {
        return ticketHistoryRepository.findAllByTicket_IdOrderByOccurredAtAsc(ticketId);
    }

    // دریافت تاریخچه عملیات انجام‌شده توسط یک کاربر
    public List<TicketHistory> findByActorUserId(UUID actorUserId) {
        return ticketHistoryRepository.findByActorUserId(actorUserId);
    }

    // حذف یک رکورد تاریخچه بر اساس شناسه
    public void deleteById(UUID id) {
        if (!ticketHistoryRepository.existsById(id)) {
            throw new TicketHistoryNotFoundException(id);
        }

        ticketHistoryRepository.deleteById(id);
    }
}
