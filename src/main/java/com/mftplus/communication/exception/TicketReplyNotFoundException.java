package com.mftplus.communication.exception;

import java.util.UUID;

/**
 * استثنای مربوط به عدم یافتن پاسخ تیکت در سامانه.
 *
 * <p>در صورتی که پاسخی برای تیکت با شناسه مشخص‌شده در پایگاه داده
 * وجود نداشته باشد، این خطا پرتاب می‌شود.</p>
 *
 * @author communication-team
 * @since 1.0.0
 */
public class TicketReplyNotFoundException extends RuntimeException {

    /**
     * سازنده با پیام پیش‌فرض بر اساس شناسه پاسخ تیکت.
     *
     * @param id شناسه یکتای پاسخ تیکت
     */
    public TicketReplyNotFoundException(UUID id) {
        super("Ticket reply not found with id: " + id);
    }

    /**
     * سازنده با پیام خطای سفارشی.
     *
     * @param message شرح پیام خطا
     */
    public TicketReplyNotFoundException(String message) {
        super(message);
    }
}
