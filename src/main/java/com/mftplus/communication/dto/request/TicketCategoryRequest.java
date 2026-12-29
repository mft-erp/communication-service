package com.mftplus.communication.dto.request;

import com.mftplus.communication.dto.response.TicketCategoryResponse;
import com.mftplus.communication.model.TicketCategory;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * <p>درخواست ایجاد یا ویرایش دسته‌بندی تیکت.
 *
 * <p>فیلد {@code title} اجباری است و عنوان دسته‌بندی را مشخص می‌کند.
 * فیلد {@code description} اختیاری بوده و توضیحات تکمیلی دسته‌بندی را نگه می‌دارد.
 *
 * @param title عنوان دسته‌بندی تیکت، اجباری و حداکثر ۱۰۰ کاراکتر
 * @param description توضیحات تکمیلی دسته‌بندی، اختیاری و حداکثر ۵۰۰ کاراکتر
 *
 * @author communication-team
 * @since 1.0.0
 * @see TicketCategoryResponse
 * @see TicketCategory
 */
public record TicketCategoryRequest(

        @NotBlank(message = "Title is required")
        @Size(max = 100, message = "Title cannot exceed 100 characters")
        @Schema(example = "Technical Support", description = "Title of the ticket category")
        String title,

        @Size(max = 500, message = "Description cannot exceed 500 characters")
        @Schema(example = "Issues related to infrastructure, network and servers", description = "Description of the category")
        String description
) {
}