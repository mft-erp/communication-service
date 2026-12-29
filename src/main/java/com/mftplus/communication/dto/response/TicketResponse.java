package com.mftplus.communication.dto.response;

import com.mftplus.communication.dto.request.TicketRequest;
import com.mftplus.communication.enums.TicketPriority;
import com.mftplus.communication.enums.TicketStatus;
import com.mftplus.communication.model.Ticket;

import java.time.Instant;
import java.util.UUID;

/**
 * پاسخ API برای اطلاعات یک تیکت.
 *
 * <p>نمای فقط‌خواندنی {@link Ticket} است که برای نمایش جزئیات تیکت
 * به کاربران یا کارشناسان پشتیبانی استفاده می‌شود.
 *
 * @param id شناسه یکتای تیکت
 * @param ticketNumber شماره رهگیری یکتای تیکت
 * @param title عنوان تیکت
 * @param description شرح تیکت
 * @param requesterUserId شناسه کاربر درخواست‌کننده
 * @param assignedUserId شناسه کارشناس مسئول رسیدگی (در صورت تخصیص)
 * @param departmentId شناسه دپارتمان مربوطه
 * @param status وضعیت جاری تیکت
 * @param priority اولویت تیکت
 * @param categoryId شناسه دسته‌بندی تیکت
 * @param closedAt زمان بسته شدن تیکت (در صورت مختومه بودن)
 *
 * @author communication-team
 * @since 1.0.0
 * @see TicketRequest
 * @see Ticket
 */
public record TicketResponse(
        UUID id,
        String ticketNumber,
        String title,
        String description,
        UUID requesterUserId,
        UUID assignedUserId,
        UUID departmentId,
        TicketStatus status,
        TicketPriority priority,
        UUID categoryId,
        Instant closedAt
) {
}