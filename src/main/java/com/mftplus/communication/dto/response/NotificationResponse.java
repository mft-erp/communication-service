package com.mftplus.communication.dto.response;

import com.mftplus.communication.dto.request.NotificationRequest;
import com.mftplus.communication.model.Notification;

import java.time.Instant;
import java.util.UUID;

/**
 * پاسخ API برای اطلاعات یک اعلان.
 *
 * <p>نمای فقط‌خواندنی {@link Notification} است که جهت نمایش
 * اعلان‌ها و وضعیت خوانده شدن آن‌ها به کاربر برگردانده می‌شود.
 *
 * @param id شناسه یکتای اعلان
 * @param recipientUserId شناسه کاربر دریافت‌کننده
 * @param title عنوان اعلان
 * @param content محتوای اعلان
 * @param sourceService نام سرویس مبدأ ایجاد اعلان
 * @param referenceId شناسه مرجع مرتبط
 * @param read وضعیت خوانده شدن اعلان
 * @param readAt زمان خوانده شدن اعلان
 *
 * @author communication-team
 * @since 1.0.0
 * @see NotificationRequest
 * @see Notification
 */
public record NotificationResponse(
        UUID id,
        UUID recipientUserId,
        String title,
        String content,
        String sourceService,
        UUID referenceId,
        Boolean read,
        Instant readAt
) {
}