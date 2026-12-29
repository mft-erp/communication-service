package com.mftplus.communication.dto.request;

import com.mftplus.communication.dto.response.TicketHistoryResponse;
import com.mftplus.communication.model.TicketHistory;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

/**
 * <p>درخواست ثبت تاریخچه و رخداد برای تیکت.
 *
 * <p>این مدل برای لاگ کردن تغییر وضعیت‌ها، ارجاعات و اقدامات انجام‌شده روی تیکت
 * توسط کاربران یا سرویس‌ها استفاده می‌شود.
 *
 * @param ticketId شناسه یکتای تیکت مربوطه
 * @param actorUserId شناسه کاربر انجام‌دهنده عملیات
 * @param action عنوان یا نوع اقدام انجام‌شده
 * @param details توضیحات و جزئیات تکمیلی تغییرات
 *
 * @author communication-team
 * @since 1.0.0
 * @see TicketHistoryResponse
 * @see TicketHistory
 */
public record TicketHistoryRequest(

        @NotNull(message = "Ticket ID is required")
        @Schema(description = "Unique identifier of the ticket", example = "e7b8c2a1-5d4e-4f3b-8a1c-9d0e2f1a3b4c")
        UUID ticketId,

        @NotNull(message = "Actor user ID is required")
        @Schema(description = "User ID of the person performing the action", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
        UUID actorUserId,

        @NotBlank(message = "Action is required")
        @Size(max = 100, message = "Action cannot exceed 100 characters")
        @Schema(description = "Action performed on the ticket", example = "STATUS_CHANGED")
        String action,

        @Size(max = 1000, message = "Details cannot exceed 1000 characters")
        @Schema(description = "Additional details or notes about the action", example = "Ticket status changed from OPEN to IN_PROGRESS")
        String details
) {
}