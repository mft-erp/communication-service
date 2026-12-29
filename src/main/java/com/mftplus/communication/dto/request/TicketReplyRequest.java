package com.mftplus.communication.dto.request;

import com.mftplus.communication.dto.response.TicketReplyResponse;
import com.mftplus.communication.model.TicketReply;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

/**
 * <p>درخواست ثبت پاسخ جدید برای یک تیکت.
 *
 * <p>شامل شناسه تیکت، شناسه کاربر ارسال‌کننده و متن پاسخ است.
 * تمامی فیلدها اجباری هستند.
 *
 * @param ticketId شناسه یکتای تیکت مربوطه
 * @param senderUserId شناسه کاربر ارسال‌کننده پاسخ
 * @param content متن پاسخ، حداکثر ۲۰۰۰ کاراکتر
 *
 * @author communication-team
 * @since 1.0.0
 * @see TicketReplyResponse
 * @see TicketReply
 */
public record TicketReplyRequest(

        @NotNull(message = "Ticket ID is required")
        @Schema(description = "ID of the target ticket", example = "e7b8c2a1-5d4e-4f3b-8a1c-9d0e2f1a3b4c")
        UUID ticketId,

        @NotNull(message = "Sender user ID is required")
        @Schema(description = "User ID of the responder", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
        UUID senderUserId,

        @NotBlank(message = "Content is required")
        @Size(max = 2000, message = "Content cannot exceed 2000 characters")
        @Schema(description = "Text content of the reply", example = "Your request was processed and your access level has been updated.")
        String content
) {
}