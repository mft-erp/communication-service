package com.mftplus.communication.service;

import com.mftplus.communication.enums.TicketStatus;
import com.mftplus.communication.exception.TicketNotFoundException;
import com.mftplus.communication.model.Ticket;
import com.mftplus.communication.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TicketService {

    // ارجاع به ریپازیتوری تیکت برای ارتباط با پایگاه داده
    private final TicketRepository ticketRepository;

    //سازنده کلاس جهت تزریق وابستگی
    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    // ذخیره تیکت
    public Ticket save(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    // دریافت لیست تمام تیکت‌ها
    public List<Ticket> findAll() {
        return ticketRepository.findAll();
    }

    // پیدا کردن تیکت بر اساس شناسه
    public Ticket findById(UUID id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));
    }

    // پیدا کردن تیکت بر اساس شماره پیگیری تیکت
    public Ticket findByTicketNumber(String ticketNumber) {
        return ticketRepository.findByTicketNumber(ticketNumber)
                .orElseThrow(() -> new TicketNotFoundException("Ticket with number " + ticketNumber + " not found"));
    }

    // دریافت لیست تیکت‌های ثبت شده توسط یک کاربر خاص
    public List<Ticket> findByRequesterUserId(UUID requesterUserId) {
        return ticketRepository.findByRequesterUserId(requesterUserId);
    }

    // دریافت لیست تیکت‌های ارجاع شده به یک پشتیبان خاص
    public List<Ticket> findAllByAssignedToUserId(UUID assignedToUserId) {
        return ticketRepository.findAllByAssignedToUserId(assignedToUserId);
    }

    // فیلتر کردن لیست تیکت‌ها بر اساس وضعیت
    public List<Ticket> findByStatus(TicketStatus status) {
        return ticketRepository.findByStatus(status);
    }

    // حذف فیزیکی تیکت بر اساس شناسه
    public void deleteById(UUID id) {
        if (!ticketRepository.existsById(id)) {
            throw new TicketNotFoundException(id);
        }
        ticketRepository.deleteById(id);
    }
}