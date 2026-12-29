package com.mftplus.communication.dto.request;

import com.mftplus.communication.dto.response.MessageResponse;
import com.mftplus.communication.model.Message;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

/**
 * <p>درخواست ارسال پیام جدید در یک گفتگو.
 *
 * <p>شامل شناسه گفتگو، شناسه فرستنده و متن پیام است.
 * زمان ارسال پیام ({@code sentAt}) به صورت خودکار توسط سرور تنظیم می‌شود.
 *
 * @param conversationId شناسه یکتای گفتگوی مقصد
 * @param senderUserId شناسه کاربر ارسال‌کننده پیام
 * @param content متن پیام ارسالی
 *
 * @author communication-team
 * @since 1.0.0
 * @see MessageResponse
 * @see Message
 */
public record MessageRequest(

        @NotNull(message = "Conversation ID is required")
        @Schema(description = "ID of the target conversation", example = "9b1deb4d-3b7d-4bad-9bdd-2b0d7b3dcb6d")
        UUID conversationId,

        @NotNull(message = "Sender user ID is required")
        @Schema(description = "User ID of the message sender", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
        UUID senderUserId,

        @NotBlank(message = "Message content cannot be blank")
        @Size(max = 4000, message = "Message content cannot exceed 4000 characters")
        @Schema(description = "Text content of the message", example = "Hello, please review the latest sprint updates.")
        String content
) {
}