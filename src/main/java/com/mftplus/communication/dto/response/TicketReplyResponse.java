package com.mftplus.communication.dto.response;

import com.mftplus.communication.dto.request.TicketReplyRequest;
import com.mftplus.communication.model.TicketReply;

import java.time.Instant;
import java.util.UUID;

/**
 * پاسخ API برای یک پاسخ ثبت‌شده روی تیکت.
 *
 * <p>نمای فقط‌خواندنی {@link TicketReply} است که به کلاینت بازگردانده می‌شود.
 * شناسه تیکت به جای خود شیء تیکت قرار داده شده است.
 *
 * @param id شناسه یکتای رکورد پاسخ
 * @param ticketId شناسه تیکتی که این پاسخ برای آن ثبت شده است
 * @param senderUserId شناسه کاربر ارسال‌کننده پاسخ
 * @param content متن ارسال‌شده
 * @param repliedAt زمان ثبت پاسخ در سامانه
 *
 * @author communication-team
 * @since 1.0.0
 * @see TicketReplyRequest
 * @see TicketReply
 */
public record TicketReplyResponse(
        UUID id,
        UUID ticketId,
        UUID senderUserId,
        String content,
        Instant repliedAt
) {
}