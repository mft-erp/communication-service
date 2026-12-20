package com.mftplus.communication.controller;

import com.mftplus.communication.model.Message;
import com.mftplus.communication.service.MessageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    // ==================== تزریق وابستگی صریح (Constructor Injection) ====================

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    // ==================== متدهای ثبت و تغییر داده (Write / CUD) ====================

    /**
     * ارسال و ذخیره یک پیام جدید
     */
    @PostMapping
    public ResponseEntity<Message> createMessage(@RequestBody Message message) {
        Message savedMessage = messageService.save(message);
        return new ResponseEntity<>(savedMessage, HttpStatus.CREATED);
    }

    /**
     * حذف فیزیکی یک پیام با شناسه
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMessage(@PathVariable UUID id) {
        messageService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ==================== متدهای واکشی و جست‌وجو (Read) ====================

    /**
     * دریافت لیست تمام پیام‌های سیستم
     */
    @GetMapping
    public ResponseEntity<List<Message>> getAllMessages() {
        List<Message> messages = messageService.findAll();
        return ResponseEntity.ok(messages);
    }

    /**
     * دریافت جزئیات یک پیام با شناسه
     */
    @GetMapping("/{id}")
    public ResponseEntity<Message> getMessageById(@PathVariable UUID id) {
        Message message = messageService.findById(id);
        return ResponseEntity.ok(message);
    }

    /**
     * دریافت تمام پیام‌های متعلق به یک مکالمه خاص (تاریخچه چت)
     */
    @GetMapping("/conversation/{conversationId}")
    public ResponseEntity<List<Message>> getMessagesByConversationId(@PathVariable UUID conversationId) {
        List<Message> messages = messageService.findAllByConversation_Id(conversationId);
        return ResponseEntity.ok(messages);
    }

    /**
     * دریافت تمام پیام‌های ارسال‌شده توسط یک کاربر خاص
     */
    @GetMapping("/sender/{senderUserId}")
    public ResponseEntity<List<Message>> getMessagesBySenderUserId(@PathVariable UUID senderUserId) {
        List<Message> messages = messageService.findBySenderUserId(senderUserId);
        return ResponseEntity.ok(messages);
    }
}