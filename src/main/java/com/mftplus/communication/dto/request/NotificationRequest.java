package com.mftplus.communication.dto.request;

import com.mftplus.communication.dto.response.NotificationResponse;
import com.mftplus.communication.model.Notification;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

/**
 * <p>درخواست ایجاد و ارسال اعلان جدید در سامانه.
 *
 * <p>معمولاً توسط سایر میکروسرویس‌ها یا فرآیندهای سیستمی فراخوانی می‌شود
 * تا اعلانی برای کاربر ثبت گردد. فیلد وضعیت خوانده شدن به صورت پیش‌فرض false خواهد بود.
 *
 * @param recipientUserId شناسه کاربر دریافت‌کننده اعلان
 * @param title عنوان اعلان
 * @param content محتوای تفصیلی اعلان
 * @param sourceService نام سرویس مبدأ ارسال‌کننده اعلان
 * @param referenceId شناسه مرجع مرتبط با اعلان در سرویس مبدأ (اختیاری)
 *
 * @author communication-team
 * @since 1.0.0
 * @see NotificationResponse
 * @see Notification
 */
public record NotificationRequest(

        @NotNull(message = "Recipient user ID is required")
        @Schema(description = "User ID of the recipient", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
        UUID recipientUserId,

        @NotBlank(message = "Title is required")
        @Size(max = 255, message = "Title cannot exceed 255 characters")
        @Schema(description = "Title of the notification", example = "Leave Request Approved")
        String title,

        @NotBlank(message = "Content is required")
        @Schema(description = "Detailed content of the notification", example = "Your leave request for 2026-04-15 has been approved by your manager.")
        String content,

        @NotBlank(message = "Source service name is required")
        @Size(max = 100, message = "Source service name cannot exceed 100 characters")
        @Schema(description = "Originating microservice name", example = "hr-service")
        String sourceService,

        @Schema(description = "Reference entity ID from the source service", example = "7c9e6679-7425-40de-944b-e07fc1f90ae7")
        UUID referenceId
) {
}