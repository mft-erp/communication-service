package com.mftplus.communication.controller;

import com.mftplus.communication.enums.TicketStatus;
import com.mftplus.communication.model.Ticket;
import com.mftplus.communication.service.TicketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    // ==================== تزریق وابستگی صریح (Constructor Injection) ====================

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    // ==================== متدهای ثبت و تغییر داده (Write / CUD) ====================

    /**
     * ایجاد و ثبت تیکت پشتیبانی جدید
     */
    @PostMapping
    public ResponseEntity<Ticket> createTicket(@RequestBody Ticket ticket) {
        Ticket savedTicket = ticketService.save(ticket);
        return new ResponseEntity<>(savedTicket, HttpStatus.CREATED);
    }

    /**
     * حذف یک تیکت بر اساس شناسه
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable UUID id) {
        ticketService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ==================== متدهای واکشی و جست‌وجو (Read) ====================

    /**
     * دریافت لیست تمام تیکت‌های سیستم
     */
    @GetMapping
    public ResponseEntity<List<Ticket>> getAllTickets() {
        List<Ticket> tickets = ticketService.findAll();
        return ResponseEntity.ok(tickets);
    }

    /**
     * دریافت جزئیات یک تیکت با شناسه یکتا
     */
    @GetMapping("/{id}")
    public ResponseEntity<Ticket> getTicketById(@PathVariable UUID id) {
        Ticket ticket = ticketService.findById(id);
        return ResponseEntity.ok(ticket);
    }

    /**
     * رهگیری و استخراج تیکت بر اساس شماره پیگیری تیکت (مانند TCK-1001)
     */
    @GetMapping("/ticket-number/{ticketNumber}")
    public ResponseEntity<Ticket> getTicketByTicketNumber(@PathVariable String ticketNumber) {
        Ticket ticket = ticketService.findByTicketNumber(ticketNumber);
        return ResponseEntity.ok(ticket);
    }

    /**
     * دریافت تمام تیکت‌های ایجادشده توسط یک متقاضی خاص
     */
    @GetMapping("/requester/{requesterUserId}")
    public ResponseEntity<List<Ticket>> getTicketsByRequesterUserId(@PathVariable UUID requesterUserId) {
        List<Ticket> tickets = ticketService.findByRequesterUserId(requesterUserId);
        return ResponseEntity.ok(tickets);
    }

    /**
     * دریافت تمام تیکت‌های ارجاع‌شده یا محول‌شده به یک کارشناس پشتیبانی
     */
    @GetMapping("/assigned-to/{assignedToUserId}")
    public ResponseEntity<List<Ticket>> getTicketsByAssignedToUserId(@PathVariable UUID assignedToUserId) {
        List<Ticket> tickets = ticketService.findAllByAssignedToUserId(assignedToUserId);
        return ResponseEntity.ok(tickets);
    }

    /**
     * فیلتر تیکت‌ها بر اساس وضعیت آن‌ها (OPEN، IN_PROGRESS، CLOSED و ...)
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Ticket>> getTicketsByStatus(@PathVariable TicketStatus status) {
        List<Ticket> tickets = ticketService.findByStatus(status);
        return ResponseEntity.ok(tickets);
    }
}