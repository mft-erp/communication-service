package com.mftplus.communication.exception;

import java.util.UUID;

/**
 * استثنای مربوط به عدم یافتن دسته‌بندی تیکت در سامانه.
 *
 * <p>در صورتی که رکوردی با شناسه یا مشخصات تعیین‌شده در پایگاه داده
 * وجود نداشته باشد، این خطا پرتاب می‌شود.</p>
 *
 * @author communication-team
 * @since 1.0.0
 */
public class TicketCategoryNotFoundException extends RuntimeException {

    /**
     * سازنده با پیام پیش‌فرض بر اساس شناسه دسته‌بندی تیکت.
     *
     * @param id شناسه یکتای دسته‌بندی تیکت
     */
    public TicketCategoryNotFoundException(UUID id) {
        super("Ticket category not found with id: " + id);
    }

    /**
     * سازنده با پیام خطای سفارشی.
     *
     * @param message شرح پیام خطا
     */
    public TicketCategoryNotFoundException(String message) {
        super(message);
    }
}