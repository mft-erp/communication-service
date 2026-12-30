package com.mftplus.communication.service;

import com.mftplus.communication.dto.PageResponse;
import com.mftplus.communication.dto.request.TicketRequest;
import com.mftplus.communication.dto.response.TicketResponse;
import com.mftplus.communication.enums.TicketPriority;
import com.mftplus.communication.enums.TicketStatus;
import com.mftplus.communication.exception.TicketCategoryNotFoundException;
import com.mftplus.communication.exception.TicketNotFoundException;
import com.mftplus.communication.mapper.TicketMapper;
import com.mftplus.communication.model.Ticket;
import com.mftplus.communication.model.TicketCategory;
import com.mftplus.communication.repository.TicketCategoryRepository;
import com.mftplus.communication.repository.TicketRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت تیکت‌های پشتیبانی.
 */
@Service
@Transactional
public class TicketService {

    private final TicketRepository ticketRepository;
    private final TicketCategoryRepository ticketCategoryRepository;
    private final TicketMapper ticketMapper;

    // تزریق سازنده (Constructor Injection)
    public TicketService(TicketRepository ticketRepository,
                         TicketCategoryRepository ticketCategoryRepository,
                         TicketMapper ticketMapper) {
        this.ticketRepository = ticketRepository;
        this.ticketCategoryRepository = ticketCategoryRepository;
        this.ticketMapper = ticketMapper;
    }

    /**
     * متد کمکی برای واکشی تیکت یا پرتاب خطا در صورت پیدا نشدن یا حذف منطقی.
     */
    private Ticket getTicket(UUID id) {
        return ticketRepository.findById(id)
                .filter(ticket -> !ticket.isDeleted())
                .orElseThrow(() -> new TicketNotFoundException("Ticket not found with id: " + id));
    }

    /**
     * متد کمکی برای واکشی دسته‌بندی تیکت از ریپازیتوری.
     */
    private TicketCategory getTicketCategory(UUID categoryId) {
        return ticketCategoryRepository.findById(categoryId)
                .filter(category -> !category.isDeleted())
                .orElseThrow(() -> new TicketCategoryNotFoundException("Ticket category not found with id: " + categoryId));
    }

    /**
     * تولید شماره یکتا برای تیکت.
     */
    private String generateUniqueTicketNumber() {
        String ticketNumber;
        do {
            ticketNumber = "TCK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        } while (ticketRepository.existsByTicketNumber(ticketNumber));
        return ticketNumber;
    }

    /**
     * ثبت تیکت جدید.
     */
    public TicketResponse save(TicketRequest request) {
        Ticket ticket = ticketMapper.toEntity(request);

        TicketCategory category = getTicketCategory(request.categoryId());
        ticket.setCategory(category);

        ticket.setTicketNumber(generateUniqueTicketNumber());
        ticket.setStatus(TicketStatus.OPEN);

        if (ticket.getPriority() == null) {
            ticket.setPriority(TicketPriority.NORMAL);
        }

        Ticket savedTicket = ticketRepository.save(ticket);
        return ticketMapper.toDto(savedTicket);
    }

    /**
     * ثبت گروهی تیکت‌ها.
     */
    public List<TicketResponse> saveAll(List<TicketRequest> requests) {
        return requests.stream()
                .map(this::save)
                .toList();
    }

    /**
     * ویرایش تیکت.
     */
    public TicketResponse update(UUID id, TicketRequest request) {
        Ticket ticket = getTicket(id);

        ticket.setSubject(request.title());
        ticket.setDescription(request.description());

        if (request.priority() != null) {
            ticket.setPriority(request.priority());
        }
        if (request.categoryId() != null &&
                (ticket.getCategory() == null || !ticket.getCategory().getId().equals(request.categoryId()))) {
            ticket.setCategory(getTicketCategory(request.categoryId()));
        }

        if (request.departmentId() != null) {
            ticket.setDepartmentId(request.departmentId());
        }

        Ticket updatedTicket = ticketRepository.save(ticket);
        return ticketMapper.toDto(updatedTicket);
    }

    /**
     * یافتن تیکت بر اساس شناسه.
     */
    @Transactional(readOnly = true)
    public TicketResponse findById(UUID id) {
        return ticketMapper.toDto(getTicket(id));
    }

    /**
     * یافتن تیکت با شماره تیکت.
     */
    @Transactional(readOnly = true)
    public TicketResponse findByTicketNumber(String ticketNumber) {
        Ticket ticket = ticketRepository.findByTicketNumber(ticketNumber)
                .filter(t -> !t.isDeleted())
                .orElseThrow(() -> new TicketNotFoundException("Ticket not found with number: " + ticketNumber));
        return ticketMapper.toDto(ticket);
    }

    /**
     * دریافت همه تیکت‌ها با صفحه‌بندی.
     */
    @Transactional(readOnly = true)
    public PageResponse<TicketResponse> findAllPagging(Pageable pageable) {
        Page<TicketResponse> page = ticketRepository.findAll(pageable)
                .map(ticket -> ticketMapper.toDto(ticket));
        return PageResponse.from(page);
    }

    /**
     * دریافت تیکت‌های یک کاربر با صفحه‌بندی.
     */
    @Transactional(readOnly = true)
    public PageResponse<TicketResponse> findAllByRequesterUserId(UUID requesterUserId, Pageable pageable) {
        Page<TicketResponse> page = ticketRepository.findAllByRequesterUserId(requesterUserId, pageable)
                .map(ticket -> ticketMapper.toDto(ticket));
        return PageResponse.from(page);
    }

    /**
     * دریافت تیکت‌های یک کارشناس با صفحه‌بندی.
     */
    @Transactional(readOnly = true)
    public PageResponse<TicketResponse> findAllByAssignedToUserId(UUID assignedToUserId, Pageable pageable) {
        Page<TicketResponse> page = ticketRepository.findAllByAssignedToUserId(assignedToUserId, pageable)
                .map(ticket -> ticketMapper.toDto(ticket));
        return PageResponse.from(page);
    }

    /**
     * دریافت تیکت‌ها بر اساس وضعیت با صفحه‌بندی.
     */
    @Transactional(readOnly = true)
    public PageResponse<TicketResponse> findAllByStatus(TicketStatus status, Pageable pageable) {
        Page<TicketResponse> page = ticketRepository.findAllByStatus(status, pageable)
                .map(ticket -> ticketMapper.toDto(ticket));
        return PageResponse.from(page);
    }

    /**
     * حذف نرم تیکت.
     */
    public void deleteById(UUID id) {
        Ticket ticket = getTicket(id);
        ticket.setDeleted(true);
        ticket.setDeletedAt(Instant.now());
        ticketRepository.save(ticket);
    }

    /**
     * حذف نرم گروهی.
     */
    public void deleteAllById(List<UUID> ids) {
        ids.forEach(this::deleteById);
    }
}