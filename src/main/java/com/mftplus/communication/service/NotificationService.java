package com.mftplus.communication.service;

import com.mftplus.communication.dto.request.NotificationRequest;
import com.mftplus.communication.dto.response.NotificationResponse;
import com.mftplus.communication.dto.PageResponse;
import com.mftplus.communication.exception.NotificationNotFoundException;
import com.mftplus.communication.mapper.NotificationMapper;
import com.mftplus.communication.model.Notification;
import com.mftplus.communication.repository.NotificationRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت اعلان‌های سامانه (Notification).
 *
 * <p>این سرویس عملیات ایجاد اعلان جدید، دریافت اعلان‌های کاربر،
 * علامت‌گذاری به عنوان خوانده‌شده، دریافت تعداد اعلان‌های خوانده‌نشده
 * و حذف نرم اعلان‌ها را فراهم می‌کند.</p>
 *
 * @author communication-team
 * @since 1.0.0
 */
@Service
@Slf4j
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final NotificationMapper notificationMapper;

    /**
     * تزریق وابستگی‌ها از طریق سازنده (Constructor Injection).
     */
    public NotificationService(NotificationRepository notificationRepository,
                               NotificationMapper notificationMapper) {
        this.notificationRepository = notificationRepository;
        this.notificationMapper = notificationMapper;
    }

    // =========================================================================
    // Create (ایجاد اعلان جدید)
    // =========================================================================

    /**
     * ایجاد و ارسال یک اعلان جدید برای کاربر مقصد.
     * وضعیت خوانده شدن به صورت پیش‌فرض false تنظیم می‌گردد.
     *
     * @param request اطلاعات اعلان ارسالی
     * @return اطلاعات اعلان ذخیره‌شده
     */
    @Transactional
    public NotificationResponse create(NotificationRequest request) {
        log.info("Creating notification for user: {} from source: {}",
                request.recipientUserId(), request.sourceService());

        Notification notification = notificationMapper.toEntity(request);
        notification.setRead(false);
        notification.setReadAt(null);

        Notification saved = notificationRepository.save(notification);
        log.info("Notification created successfully with id: {}", saved.getId());

        return notificationMapper.toDto(saved);
    }

    // =========================================================================
    // Read (واکشی و جستجوی اعلان‌ها)
    // =========================================================================

    /**
     * واکشی اعلان با شناسه یکتا.
     *
     * @param id شناسه اعلان
     * @return پاسخ حاوی اطلاعات اعلان
     */
    @Transactional(readOnly = true)
    public NotificationResponse findById(UUID id) {
        log.debug("Fetching notification by id: {}", id);
        Notification notification = getNotificationEntity(id);
        return notificationMapper.toDto(notification);
    }

    /**
     * دریافت تمام اعلان‌های موجود در سیستم با صفحه‌بندی.
     *
     * @param pageable پارامترهای صفحه‌بندی
     * @return صفحه اطلاعات اعلان‌ها
     */
    @Transactional(readOnly = true)
    public PageResponse<NotificationResponse> findAll(Pageable pageable) {
        log.debug("Fetching notifications with pagination: {}", pageable);
        Page<NotificationResponse> page = notificationRepository.findAll(pageable)
                .map(notification -> notificationMapper.toDto(notification));
        return PageResponse.from(page);
    }

    /**
     * دریافت تمام اعلان‌های متعلق به یک کاربر خاص به ترتیب از جدیدترین.
     *
     * @param recipientUserId شناسه کاربر گیرنده
     * @return لیست اعلان‌های کاربر
     */
    @Transactional(readOnly = true)
    public List<NotificationResponse> findAllByRecipientUserId(UUID recipientUserId) {
        log.debug("Fetching all notifications for user: {}", recipientUserId);
        List<Notification> notifications = notificationRepository.findAllByRecipientUserIdOrderByCreatedAtDesc(recipientUserId);
        return notificationMapper.toResponseList(notifications);
    }

    /**
     * دریافت فقط اعلان‌های خوانده‌نشده یک کاربر.
     *
     * @param recipientUserId شناسه کاربر گیرنده
     * @return لیست اعلان‌های خوانده‌نشده
     */
    @Transactional(readOnly = true)
    public List<NotificationResponse> findUnreadByRecipientUserId(UUID recipientUserId) {
        log.debug("Fetching unread notifications for user: {}", recipientUserId);
        List<Notification> notifications = notificationRepository.findAllByRecipientUserIdAndReadFalse(recipientUserId);
        return notificationMapper.toResponseList(notifications);
    }

    /**
     * شمارش تعداد اعلان‌های خوانده‌نشده برای نمایش روی آیکون زنگوله نوتیفیکیشن.
     *
     * @param recipientUserId شناسه کاربر گیرنده
     * @return تعداد اعلان‌های خوانده‌نشده
     */
    @Transactional(readOnly = true)
    public long countUnreadByRecipientUserId(UUID recipientUserId) {
        log.debug("Counting unread notifications for user: {}", recipientUserId);
        return notificationRepository.countByRecipientUserIdAndReadFalse(recipientUserId);
    }

    // =========================================================================
    // Update / Mark As Read (علامت‌گذاری به عنوان خوانده‌شده)
    // =========================================================================

    /**
     * علامت‌گذاری یک اعلان مشخص به عنوان خوانده‌شده.
     *
     * @param id شناسه اعلان
     * @return اعلان به‌روزشده
     */
    @Transactional
    public NotificationResponse markAsRead(UUID id) {
        log.info("Marking notification as read with id: {}", id);
        Notification notification = getNotificationEntity(id);

        if (Boolean.FALSE.equals(notification.getRead())) {
            notification.setRead(true);
            notification.setReadAt(Instant.now());
            notification = notificationRepository.save(notification);
            log.info("Notification with id: {} marked as read at {}", id, notification.getReadAt());
        }

        return notificationMapper.toDto(notification);
    }

    /**
     * علامت‌گذاری اعلان به عنوان خوانده‌شده با بررسی امنیتی تعلق داشتن به کاربر گیرنده.
     *
     * @param id شناسه اعلان
     * @param recipientUserId شناسه کاربر گیرنده
     * @return اعلان به‌روزشده
     */
    @Transactional
    public NotificationResponse markAsReadByRecipient(UUID id, UUID recipientUserId) {
        log.info("Marking notification as read with id: {} for user: {}", id, recipientUserId);

        Notification notification = notificationRepository.findByIdAndRecipientUserId(id, recipientUserId)
                .orElseThrow(() -> {
                    log.warn("Notification {} not found for user {}", id, recipientUserId);
                    return new NotificationNotFoundException(
                            "Notification " + id + " not found for user " + recipientUserId);
                });

        if (Boolean.FALSE.equals(notification.getRead())) {
            notification.setRead(true);
            notification.setReadAt(Instant.now());
            notification = notificationRepository.save(notification);
        }

        return notificationMapper.toDto(notification);
    }

    /**
     * علامت‌گذاری تمام اعلان‌های خوانده‌نشده یک کاربر به عنوان خوانده‌شده به صورت گروهی.
     *
     * @param recipientUserId شناسه کاربر
     */
    @Transactional
    public void markAllAsRead(UUID recipientUserId) {
        log.info("Marking all notifications as read for user: {}", recipientUserId);
        List<Notification> unreadList = notificationRepository.findAllByRecipientUserIdAndReadFalse(recipientUserId);
        Instant now = Instant.now();
        unreadList.forEach(notification -> {
            notification.setRead(true);
            notification.setReadAt(now);
        });

        notificationRepository.saveAll(unreadList);
        log.info("Marked {} notifications as read for user: {}", unreadList.size(), recipientUserId);
    }

    // =========================================================================
    // Delete (حذف نرم)
    // =========================================================================

    /**
     * حذف نرم اعلان بر اساس شناسه.
     *
     * @param id شناسه اعلان
     */
    @Transactional
    public void delete(UUID id) {
        log.info("Soft deleting notification with id: {}", id);

        Notification notification = getNotificationEntity(id);
        notification.setDeleted(true);
        notification.setDeletedAt(Instant.now());

        notificationRepository.save(notification);
        log.info("Notification soft deleted successfully with id: {}", id);
    }

    // =========================================================================
    // Helper Methods
    // =========================================================================

    private Notification getNotificationEntity(UUID id) {
        return notificationRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Notification not found with id: {}", id);
                    return new NotificationNotFoundException(id);
                });
    }
}