package com.mftplus.communication.controller;

import com.mftplus.communication.enums.ConversationType;
import com.mftplus.communication.model.Conversation;
import com.mftplus.communication.service.ConversationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/conversations")
public class ConversationController {

    // ==================== تزریق وابستگی صریح (Constructor Injection) ====================

    private final ConversationService conversationService;

    public ConversationController(ConversationService conversationService) {
        this.conversationService = conversationService;
    }

    // ==================== متدهای ثبت و تغییر داده (Write / CUD) ====================

    /**
     * ایجاد یک مکالمه جدید (فردی یا گروهی)
     */
    @PostMapping
    public ResponseEntity<Conversation> createConversation(@RequestBody Conversation conversation) {
        Conversation savedConversation = conversationService.save(conversation);
        return new ResponseEntity<>(savedConversation, HttpStatus.CREATED);
    }

    /**
     * حذف فیزیکی یک مکالمه با شناسه
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteConversation(@PathVariable UUID id) {
        conversationService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ==================== متدهای واکشی و جست‌وجو (Read) ====================

    /**
     * دریافت لیست تمام مکالمه‌ها
     */
    @GetMapping
    public ResponseEntity<List<Conversation>> getAllConversations() {
        List<Conversation> conversations = conversationService.findAll();
        return ResponseEntity.ok(conversations);
    }

    /**
     * دریافت یک مکالمه با شناسه یکتا
     */
    @GetMapping("/{id}")
    public ResponseEntity<Conversation> getConversationById(@PathVariable UUID id) {
        Conversation conversation = conversationService.findById(id);
        return ResponseEntity.ok(conversation);
    }

    /**
     * دریافت تمام مکالمه‌های ساخته‌شده توسط یک کاربر خاص
     */
    @GetMapping("/created-by/{userId}")
    public ResponseEntity<List<Conversation>> getConversationsByCreatedByUserId(@PathVariable UUID userId) {
        List<Conversation> conversations = conversationService.findByCreatedByUserId(userId);
        return ResponseEntity.ok(conversations);
    }

    /**
     * دریافت مکالمه‌ها بر اساس نوع مکالمه (DIRECT یا GROUP)
     */
    @GetMapping("/type/{type}")
    public ResponseEntity<List<Conversation>> getConversationsByType(@PathVariable ConversationType type) {
        List<Conversation> conversations = conversationService.findByType(type);
        return ResponseEntity.ok(conversations);
    }

    /**
     * جست‌وجوی متنی در عنوان مکالمه‌ها بدون حساسیت به حروف کوچک و بزرگ
     */
    @GetMapping("/search")
    public ResponseEntity<List<Conversation>> searchConversationsByTitle(@RequestParam String title) {
        List<Conversation> conversations = conversationService.findByTitleContainingIgnoreCase(title);
        return ResponseEntity.ok(conversations);
    }
}