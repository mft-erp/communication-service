package com.mftplus.communication.exception;

import java.util.UUID;

/**
 * استثنای مربوط به عدم یافتن تیکت در سامانه.
 *
 * <p>در صورتی که تیکتی با شناسه مشخص‌شده در پایگاه داده
 * وجود نداشته باشد، این خطا پرتاب می‌شود.</p>
 *
 * @author communication-team
 * @since 1.0.0
 */
public class TicketNotFoundException extends RuntimeException {

    /**
     * سازنده با پیام پیش‌فرض بر اساس شناسه تیکت.
     *
     * @param id شناسه یکتای تیکت
     */
    public TicketNotFoundException(UUID id) {
        super("Ticket not found with id: " + id);
    }

    /**
     * سازنده با پیام خطای سفارشی.
     *
     * @param message شرح پیام خطا
     */
    public TicketNotFoundException(String message) {
        super(message);
    }
}