package com.mftplus.communication.repository;

import com.mftplus.communication.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository مربوط به موجودیت اعلان‌ها (Notification).
 */
@Repository
public interface NotificationRepository extends JpaRepository<Notification, UUID> {

    /**
     * دریافت تمام اعلان‌های یک کاربر به ترتیب از جدیدترین به قدیمی‌ترین.
     */
    List<Notification> findAllByRecipientUserIdOrderByCreatedAtDesc(UUID recipientUserId);

    /**
     * دریافت اعلان‌های یک کاربر (بدون ترتیب خاص).
     */
    List<Notification> findAllByRecipientUserId(UUID recipientUserId);

    /**
     * دریافت تمام اعلان‌های خوانده‌نشده‌ی یک کاربر خاص.
     */
    List<Notification> findAllByRecipientUserIdAndReadFalse(UUID recipientUserId);

    /**
     * دریافت یک اعلان خاص بر اساس شناسه اعلان و شناسه کاربر دریافت‌کننده (بررسی دسترسی و امنیت).
     */
    Optional<Notification> findByIdAndRecipientUserId(UUID id, UUID recipientUserId);

    /**
     * شمارش تعداد اعلان‌های خوانده‌نشده‌ی یک کاربر (برای آیکون زنگوله).
     */
    long countByRecipientUserIdAndReadFalse(UUID recipientUserId);

    /**
     * بررسی وجود اعلان برای یک مرجع خاص از یک سرویس مبدأ.
     */
    boolean existsBySourceServiceAndReferenceId(String sourceService, UUID referenceId);
}