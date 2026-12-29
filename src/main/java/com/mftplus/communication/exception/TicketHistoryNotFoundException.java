package com.mftplus.communication.exception;

import java.util.UUID;

/**
 * استثنای مربوط به عدم یافتن تاریخچه تیکت در سامانه.
 *
 * <p>در صورتی که تاریخچه‌ای با شناسه مشخص‌شده در پایگاه داده
 * وجود نداشته باشد، این خطا پرتاب می‌شود.</p>
 *
 * @author communication-team
 * @since 1.0.0
 */
public class TicketHistoryNotFoundException extends RuntimeException {

    /**
     * سازنده با پیام پیش‌فرض بر اساس شناسه تاریخچه تیکت.
     *
     * @param id شناسه یکتای تاریخچه تیکت
     */
    public TicketHistoryNotFoundException(UUID id) {
        super("Ticket history not found with id: " + id);
    }

    /**
     * سازنده با پیام خطای سفارشی.
     *
     * @param message شرح پیام خطا
     */
    public TicketHistoryNotFoundException(String message) {
        super(message);
    }
}