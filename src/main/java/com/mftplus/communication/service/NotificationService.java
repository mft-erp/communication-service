package com.mftplus.communication.service;

import com.mftplus.communication.exception.NotificationNotFoundException;
import com.mftplus.communication.model.Notification;
import com.mftplus.communication.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    // سازنده کلاس جهت تزریق وابستگی ریپازیتوری
    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    // ذخیره اعلان
    public Notification save(Notification notification) {
        return notificationRepository.save(notification);
    }

    // دریافت اعلان بر اساس شناسه
    public Notification findById(UUID id) {
        return notificationRepository.findById(id)
                .orElseThrow(() -> new NotificationNotFoundException(id));
    }

    // دریافت تمامی اعلان‌ها
    public List<Notification> findAll() {
        return notificationRepository.findAll();
    }

    // دریافت اعلان‌های یک کاربر بر اساس شناسه کاربر
    public List<Notification> findAllByRecipientUserId(UUID recipientUserId) {
        return notificationRepository.findAllByRecipientUserId(recipientUserId);
    }

    // دریافت اعلان‌های خوانده نشده یک کاربر
    public List<Notification> findAllByRecipientUserIdAndReadFalse(UUID recipientUserId) {
        return notificationRepository.findAllByRecipientUserIdAndReadFalse(recipientUserId);
    }

    // حذف اعلان بر اساس شناسه
    public void deleteById(UUID id) {
        if (!notificationRepository.existsById(id)) {
            throw new NotificationNotFoundException(id);
        }
        notificationRepository.deleteById(id);
    }
}
