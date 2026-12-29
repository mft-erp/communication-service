package com.mftplus.communication.dto.response;

import com.mftplus.communication.dto.request.TicketCategoryRequest;
import com.mftplus.communication.model.TicketCategory;

import java.util.UUID;

/**
 * پاسخ API برای اطلاعات یک دسته‌بندی تیکت.
 *
 * <p>نمای فقط‌خواندنی {@link TicketCategory} است که به کلاینت برگردانده
 * می‌شود تا Entity مستقیماً به بیرون درز پیدا نکند.
 *
 * @param id شناسه یکتای دسته‌بندی
 * @param title عنوان دسته‌بندی
 * @param description توضیحات تکمیلی دسته‌بندی
 *
 * @author communication-team
 * @since 1.0.0
 * @see TicketCategoryRequest
 * @see TicketCategory
 */
public record TicketCategoryResponse(
        UUID id,
        String title,
        String description
) {
}