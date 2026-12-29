package com.mftplus.communication.dto.response;

import com.mftplus.communication.dto.request.MessageRequest;
import com.mftplus.communication.model.Message;

import java.time.Instant;
import java.util.UUID;

/**
 * پاسخ API برای اطلاعات یک پیام ارسال‌شده.
 *
 * <p>نمای فقط‌خواندنی {@link Message} است که برای نمایش پیام‌های
 * یک گفتگو همراه با زمان ارسال به کلاینت استفاده می‌شود.
 *
 * @param id شناسه یکتای پیام
 * @param conversationId شناسه گفتگوی مربوطه
 * @param senderUserId شناسه کاربر فرستنده
 * @param content متن پیام
 * @param sentAt زمان ارسال پیام
 *
 * @author communication-team
 * @since 1.0.0
 * @see MessageRequest
 * @see Message
 */
public record MessageResponse(
        UUID id,
        UUID conversationId,
        UUID senderUserId,
        String content,
        Instant sentAt
) {
}