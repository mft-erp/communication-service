package com.mftplus.communication.repository;

import com.mftplus.communication.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository مربوط به موجودیت اعلان‌ها (Notification).
 *
 * <p>این اینترفیس وظیفه تعامل با جدول notifications در دیتابیس را بر عهده دارد
 * و امکان دریافت اعلان‌ها بر اساس گیرنده، خوانده‌نشده‌ها، شمارش و متدهای امنیتی با Optional را فراهم می‌کند.</p>
 */
@Repository
public interface NotificationRepository extends JpaRepository<Notification, UUID> {

    /**
     * دریافت تمام اعلان‌های یک کاربر به ترتیب از جدیدترین به قدیمی‌ترین.
     * مرتب‌سازی بر اساس فیلد createdDate ارث‌بری شده از BaseEntity انجام می‌شود.
     *
     * @param recipientUserId شناسه کاربر دریافت‌کننده
     * @return لیست اعلان‌ها به ترتیب زمانی
     */
    List<Notification> findAllByRecipientUserIdOrderByCreatedDateDesc(UUID recipientUserId);

    /**
     * دریافت اعلان‌های یک کاربر (بدون ترتیب خاص).
     */
    List<Notification> findAllByRecipientUserId(UUID recipientUserId);

    /**
     * دریافت تمام اعلان‌های خوانده‌نشده‌ی یک کاربر خاص.
     * منطبق با فیلد read در انتیتی Notification.
     *
     * @param recipientUserId شناسه کاربر دریافت‌کننده
     * @return لیست اعلان‌های خوانده‌نشده
     */
    List<Notification> findAllByRecipientUserIdAndReadFalse(UUID recipientUserId);

    /**
     * دریافت یک اعلان خاص بر اساس شناسه اعلان و شناسه کاربر دریافت‌کننده.
     * این متد برای امنیت است تا کاربر نتواند نوتیفیکیشن شخص دیگری را با ID بخواند یا باز کند.
     * خروجی به صورت Optional است تا در صورت نبود رکورد، خطای Null رخ ندهد.
     *
     * @param id شناسه اعلان
     * @param recipientUserId شناسه کاربر گیرنده
     * @return اعلانی که کاربر مجاز به مشاهده آن است (در صورت وجود)
     */
    Optional<Notification> findByIdAndRecipientUserId(UUID id, UUID recipientUserId);

    /**
     * شمارش تعداد اعلان‌های خوانده‌نشده‌ی یک کاربر (برای نشان دادن عدد زنگوله نوتیفیکیشن).
     *
     * @param recipientUserId شناسه کاربر دریافت‌کننده
     * @return تعداد اعلان‌های خوانده‌نشده
     */
    long countByRecipientUserIdAndReadFalse(UUID recipientUserId);

    /**
     * بررسی وجود اعلان برای یک مرجع خاص از یک سرویس مبدأ (مثلاً جلوگیری از ارسال اعلان تکراری برای یک سند).
     *
     * @param sourceService نام سرویس مبدأ
     * @param referenceId شناسه رکورد مرجع
     * @return در صورت وجود اعلان قبلی مقدار true برمی‌گرداند
     */
    boolean existsBySourceServiceAndReferenceId(String sourceService, UUID referenceId);
}