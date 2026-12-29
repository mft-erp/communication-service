package com.mftplus.communication.dto.request;

import com.mftplus.communication.dto.response.TicketResponse;
import com.mftplus.communication.enums.TicketPriority;
import com.mftplus.communication.model.Ticket;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

/**
 * <p>درخواست ثبت تیکت جدید در سامانه ارتباطات.
 *
 * <p>شامل اطلاعات پایه برای آغاز فرآیند رسیدگی به درخواست یا مشکل کاربر است.
 * فیلدهای سیستمی مانند وضعیت اولیه و شماره تیکت به صورت خودکار توسط سرور تنظیم می‌شوند.
 *
 * @param title عنوان تیکت، اجباری و حداکثر ۲۵۵ کاراکتر
 * @param description شرح تفصیلی تیکت، اجباری
 * @param requesterUserId شناسه کاربر درخواست‌کننده
 * @param departmentId شناسه دپارتمان مقصد (اختیاری)
 * @param priority اولویت تیکت (در صورت عدم ارسال، به طور پیش‌فرض NORMAL خواهد بود)
 * @param categoryId شناسه دسته‌بندی تیکت
 *
 * @author communication-team
 * @since 1.0.0
 * @see TicketResponse
 * @see Ticket
 */
public record TicketRequest(

        @NotBlank(message = "Title is required")
        @Size(max = 255, message = "Title cannot exceed 255 characters")
        @Schema(description = "Title of the ticket", example = "Unable to access HR portal")
        String title,

        @NotBlank(message = "Description is required")
        @Schema(description = "Detailed description of the issue", example = "Getting 403 Forbidden error when trying to submit leave request.")
        String description,

        @NotNull(message = "Requester user ID is required")
        @Schema(description = "User ID of the requester", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
        UUID requesterUserId,

        @Schema(description = "Target department ID", example = "8a2b3c4d-5e6f-7a8b-9c0d-1e2f3a4b5c6e")
        UUID departmentId,

        @Schema(description = "Priority level of the ticket", example = "NORMAL")
        TicketPriority priority,

        @NotNull(message = "Category ID is required")
        @Schema(description = "ID of the ticket category", example = "e7b8c2a1-5d4e-4f3b-8a1c-9d0e2f1a3b4c")
        UUID categoryId
) {
}