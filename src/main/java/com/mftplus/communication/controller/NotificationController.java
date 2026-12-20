package com.mftplus.communication.controller;

import com.mftplus.communication.model.Notification;
import com.mftplus.communication.service.NotificationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    // ==================== تزریق وابستگی صریح (Constructor Injection) ====================

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    // ==================== متدهای ثبت و تغییر داده (Write / CUD) ====================

    /**
     * ایجاد و ارسال یک اعلان جدید برای کاربر
     */
    @PostMapping
    public ResponseEntity<Notification> createNotification(@RequestBody Notification notification) {
        Notification savedNotification = notificationService.save(notification);
        return new ResponseEntity<>(savedNotification, HttpStatus.CREATED);
    }

    /**
     * حذف یک اعلان با شناسه
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNotification(@PathVariable UUID id) {
        notificationService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ==================== متدهای واکشی و جست‌وجو (Read) ====================

    /**
     * دریافت لیست تمام اعلان‌های موجود در سیستم
     */
    @GetMapping
    public ResponseEntity<List<Notification>> getAllNotifications() {
        List<Notification> notifications = notificationService.findAll();
        return ResponseEntity.ok(notifications);
    }

    /**
     * دریافت یک اعلان بر اساس شناسه
     */
    @GetMapping("/{id}")
    public ResponseEntity<Notification> getNotificationById(@PathVariable UUID id) {
        Notification notification = notificationService.findById(id);
        return ResponseEntity.ok(notification);
    }

    /**
     * دریافت تمام اعلان‌های یک کاربر مشخص (اعم از خوانده‌شده و خوانده‌نشده)
     */
    @GetMapping("/recipient/{recipientUserId}")
    public ResponseEntity<List<Notification>> getNotificationsByRecipientUserId(@PathVariable UUID recipientUserId) {
        List<Notification> notifications = notificationService.findAllByRecipientUserId(recipientUserId);
        return ResponseEntity.ok(notifications);
    }

    /**
     * دریافت فقط اعلان‌های خوانده‌نشده یک کاربر مشخص (برای زنگوله نوتیفیکیشن)
     */
    @GetMapping("/recipient/{recipientUserId}/unread")
    public ResponseEntity<List<Notification>> getUnreadNotifications(@PathVariable UUID recipientUserId) {
        List<Notification> notifications = notificationService.findAllByRecipientUserIdAndReadFalse(recipientUserId);
        return ResponseEntity.ok(notifications);
    }
}