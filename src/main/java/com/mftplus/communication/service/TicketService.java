package com.mftplus.communication.service;

import com.mftplus.communication.exception.TicketNotFoundException;
import com.mftplus.communication.model.Ticket;
import com.mftplus.communication.enums.TicketStatus;
import com.mftplus.communication.repository.TicketRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت تیکت‌های پشتیبانی
 */
@Service
@Transactional(readOnly = true)
public class TicketService {

    private final TicketRepository repository;

    /**
     * تزریق وابستگی ریپازیتوری از طریق سازنده صریح
     */
    public TicketService(TicketRepository repository) {
        this.repository = repository;
    }

    // ==================== متدهای کمکی و جست‌وجوی پایه ====================

    /**
     * متد کمکی خصوصی برای واکشی تیکت با شناسه
     * در صورت نبود رکورد، استثنا پرتاب می‌شود.
     */
    private Ticket getTicket(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));
    }

    /**
     * یافتن یک تیکت بر اساس شناسه
     */
    public Ticket findById(UUID id) {
        return getTicket(id);
    }

    /**
     * یافتن یک تیکت بر اساس شماره پیگیری تیکت
     */
    public Ticket findByTicketNumber(String ticketNumber) {
        return repository.findByTicketNumber(ticketNumber)
                .orElseThrow(() -> new TicketNotFoundException(ticketNumber, true));
    }

    /**
     * دریافت لیست تمام تیکت‌ها
     */
    public List<Ticket> findAll() {
        return repository.findAll();
    }

    /**
     * دریافت لیست تیکت‌ها به صورت صفحه‌بندی‌شده
     */
    public Page<Ticket> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    /**
     * یافتن تیکت‌های ثبت‌شده توسط یک کاربر خاص
     */
    public List<Ticket> findByRequesterUserId(UUID requesterUserId) {
        return repository.findByRequesterUserId(requesterUserId);
    }

    /**
     * یافتن تیکت‌های واگذار شده به یک کارشناس خاص
     */
    public List<Ticket> findAllByAssignedToUserId(UUID assignedToUserId) {
        return repository.findAllByAssignedToUserId(assignedToUserId);
    }

    /**
     * دریافت لیست تیکت‌ها بر اساس وضعیت (باز، بسته، در حال بررسی و ...)
     */
    public List<Ticket> findByStatus(TicketStatus status) {
        return repository.findByStatus(status);
    }

    // ==================== متدهای ذخیره‌سازی و ایجاد ====================

    /**
     * ذخیره‌سازی یک تیکت جدید
     */
    @Transactional
    public Ticket save(Ticket category) {
        return repository.saveAndFlush(category);
    }

    /**
     * ذخیره‌سازی گروهی تیکت‌ها
     */
    @Transactional
    public List<Ticket> saveAll(List<Ticket> tickets) {
        return repository.saveAllAndFlush(tickets);
    }

    // ==================== متدهای به‌روزرسانی ====================

    /**
     * ویرایش کامل اطلاعات یک تیکت
     */
    @Transactional
    public Ticket update(UUID id, Ticket updatedTicket) {
        Ticket existingTicket = getTicket(id);

        existingTicket.setSubject(updatedTicket.getSubject());
        existingTicket.setDescription(updatedTicket.getDescription());
        existingTicket.setStatus(updatedTicket.getStatus());
        existingTicket.setPriority(updatedTicket.getPriority());
        existingTicket.setDepartmentId(updatedTicket.getDepartmentId());
        existingTicket.setAssignedToUserId(updatedTicket.getAssignedToUserId());

        return repository.saveAndFlush(existingTicket);
    }

    /**
     * به‌روزرسانی گروهی تیکت‌ها
     */
    @Transactional
    public List<Ticket> updateAll(List<Ticket> tickets) {
        return repository.saveAllAndFlush(tickets);
    }

    // ==================== متدهای حذف ====================
    /**
     * حذف یک تیکت با شناسه
     */
    @Transactional
    public void deleteById(UUID id) {
        Ticket ticket = getTicket(id);
        repository.delete(ticket);
    }

    /**
     * حذف گروهی تیکت‌ها بر اساس لیستی از شناسه‌ها
     */
    @Transactional
    public void deleteAllById(List<UUID> ids) {
        repository.deleteAllById(ids);
    }
}