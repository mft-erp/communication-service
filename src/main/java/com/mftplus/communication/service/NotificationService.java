package com.mftplus.communication.service;

import com.mftplus.communication.exception.NotificationNotFoundException;
import com.mftplus.communication.model.Notification;
import com.mftplus.communication.repository.NotificationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class NotificationService {

    // ==================== وابستگی‌ها ====================

    private final NotificationRepository notificationRepository;

    // ==================== سازنده صریح ====================

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    // ==================== متدهای ثبت و تغییر داده (Write) ====================

    /**
     * ایجاد و ثبت اعلان جدید
     */
    @Transactional
    public Notification save(Notification notification) {
        return notificationRepository.save(notification);
    }

    /**
     * حذف اعلان با بررسی وجود
     */
    @Transactional
    public void deleteById(UUID id) {
        if (!notificationRepository.existsById(id)) {
            throw new NotificationNotFoundException(id);
        }
        notificationRepository.deleteById(id);
    }

    // ==================== متدهای واکشی و جست‌وجو (Read) ====================

    /**
     * دریافت تمام اعلان‌ها
     */
    public List<Notification> findAll() {
        return notificationRepository.findAll();
    }

    /**
     * دریافت اعلان با شناسه
     */
    public Notification findById(UUID id) {
        return notificationRepository.findById(id)
                .orElseThrow(() -> new NotificationNotFoundException(id));
    }

    /**
     * دریافت اعلان‌های یک کاربر
     */
    public List<Notification> findAllByRecipientUserId(UUID recipientUserId) {
        return notificationRepository.findAllByRecipientUserId(recipientUserId);
    }

    /**
     * دریافت اعلان‌های خوانده‌نشده یک کاربر
     */
    public List<Notification> findAllByRecipientUserIdAndReadFalse(UUID recipientUserId) {
        return notificationRepository.findAllByRecipientUserIdAndReadFalse(recipientUserId);
    }
}