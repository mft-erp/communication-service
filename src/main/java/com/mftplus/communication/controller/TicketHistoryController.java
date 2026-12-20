package com.mftplus.communication.controller;

import com.mftplus.communication.model.TicketHistory;
import com.mftplus.communication.service.TicketHistoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/ticket-histories")
public class TicketHistoryController {

    private final TicketHistoryService service;

    public TicketHistoryController(TicketHistoryService service) {
        this.service = service;
    }

    // ==================== متدهای واکشی و جست‌وجو (Read) ====================

    @GetMapping("/{id}")
    public TicketHistory findById(@PathVariable UUID id) {
        return service.findById(id);
    }

    @GetMapping
    public List<TicketHistory> findAll() {
        return service.findAll();
    }

    @GetMapping("/page")
    public Page<TicketHistory> findAll(Pageable pageable) {
        return service.findAll(pageable);
    }

    @GetMapping("/ticket/{ticketId}")
    public List<TicketHistory> findByTicketId(@PathVariable UUID ticketId) {
        return service.findByTicketId(ticketId);
    }

    @GetMapping("/actor/{actorUserId}")
    public List<TicketHistory> findByActorUserId(@PathVariable UUID actorUserId) {
        return service.findByActorUserId(actorUserId);
    }

    // ==================== متدهای ثبت (Create) ====================

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TicketHistory save(@RequestBody TicketHistory ticketHistory) {
        return service.save(ticketHistory);
    }

    @PostMapping("/batch")
    @ResponseStatus(HttpStatus.CREATED)
    public List<TicketHistory> saveAll(@RequestBody List<TicketHistory> ticketHistories) {
        return service.saveAll(ticketHistories);
    }

    // ==================== متدهای به‌روزرسانی (Update) ====================

    @PutMapping("/{id}")
    public TicketHistory update(
            @PathVariable UUID id,
            @RequestBody TicketHistory updatedHistory
    ) {
        return service.update(id, updatedHistory);
    }

    @PutMapping("/batch")
    public List<TicketHistory> updateAll(@RequestBody List<TicketHistory> ticketHistories) {
        return service.updateAll(ticketHistories);
    }

    // ==================== متدهای حذف (Delete) ====================

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable UUID id) {
        service.deleteById(id);
    }

    @DeleteMapping("/batch")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAllById(@RequestBody List<UUID> ids) {
        service.deleteAllById(ids);
    }
}