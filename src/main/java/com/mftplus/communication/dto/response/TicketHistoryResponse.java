package com.mftplus.communication.dto.response;

import com.mftplus.communication.dto.request.TicketHistoryRequest;
import com.mftplus.communication.model.TicketHistory;

import java.time.Instant;
import java.util.UUID;

/**
 * پاسخ API برای تاریخچه رخدادهای تیکت.
 *
 * <p>نمای فقط‌خواندنی {@link TicketHistory} است که زنجیره تغییرات
 * اعمال‌شده روی تیکت را به کلاینت نمایش می‌دهد.
 *
 * @param id شناسه یکتای رکورد تاریخچه
 * @param ticketId شناسه تیکت مربوطه
 * @param actorUserId شناسه کاربر انجام‌دهنده اقدام
 * @param action عنوان اقدام صورت‌گرفته (مانند تغییر وضعیت یا ارجاع)
 * @param details توضیحات و جزئیات اقدام
 * @param occurredAt زمان وقوع رخداد در سامانه
 *
 * @author communication-team
 * @since 1.0.0
 * @see TicketHistoryRequest
 * @see TicketHistory
 */
public record TicketHistoryResponse(
        UUID id,
        UUID ticketId,
        UUID actorUserId,
        String action,
        String details,
        Instant occurredAt
) {
}