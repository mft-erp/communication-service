package com.mftplus.communication.controller;

import com.mftplus.communication.model.TicketReply;
import com.mftplus.communication.service.TicketReplyService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/ticket-replies")
public class TicketReplyController {

    private final TicketReplyService service;

    public TicketReplyController(TicketReplyService service) {
        this.service = service;
    }

    // ==================== متدهای دریافت و جست‌وجو (GET) ====================

    @GetMapping("/{id}")
    public ResponseEntity<TicketReply> findById(@PathVariable UUID id) {
        TicketReply reply = service.findById(id);
        return ResponseEntity.ok(reply);
    }

    @GetMapping
    public ResponseEntity<List<TicketReply>> findAll() {
        List<TicketReply> replies = service.findAll();
        return ResponseEntity.ok(replies);
    }

    @GetMapping("/page")
    public ResponseEntity<Page<TicketReply>> findAllPaged(Pageable pageable) {
        Page<TicketReply> page = service.findAll(pageable);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/ticket/{ticketId}")
    public ResponseEntity<List<TicketReply>> findByTicketId(@PathVariable UUID ticketId) {
        List<TicketReply> replies = service.findByTicketId(ticketId);
        return ResponseEntity.ok(replies);
    }

    @GetMapping("/sender/{senderUserId}")
    public ResponseEntity<List<TicketReply>> findBySenderUserId(@PathVariable UUID senderUserId) {
        List<TicketReply> replies = service.findBySenderUserId(senderUserId);
        return ResponseEntity.ok(replies);
    }

    // ==================== متدهای ثبت (POST) ====================

    @PostMapping
    public ResponseEntity<TicketReply> save(@Valid @RequestBody TicketReply reply) {
        TicketReply savedReply = service.save(reply);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedReply);
    }

    @PostMapping("/batch")
    public ResponseEntity<List<TicketReply>> saveAll(@Valid @RequestBody List<TicketReply> replies) {
        List<TicketReply> savedReplies = service.saveAll(replies);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedReplies);
    }

    // ==================== متدهای ویرایش (PUT) ====================

    @PutMapping("/{id}")
    public ResponseEntity<TicketReply> update(@PathVariable UUID id, @Valid @RequestBody TicketReply reply) {
        TicketReply updatedReply = service.update(id, reply);
        return ResponseEntity.ok(updatedReply);
    }

    @PutMapping("/batch")
    public ResponseEntity<List<TicketReply>> updateAll(@Valid @RequestBody List<TicketReply> replies) {
        List<TicketReply> updatedReplies = service.updateAll(replies);
        return ResponseEntity.ok(updatedReplies);
    }

    // ==================== متدهای حذف (DELETE) ====================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/batch")
    public ResponseEntity<Void> deleteAllById(@RequestBody List<UUID> ids) {
        service.deleteAllById(ids);
        return ResponseEntity.noContent().build();
    }
}