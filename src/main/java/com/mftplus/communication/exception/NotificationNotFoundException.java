package com.mftplus.communication.exception;

import java.util.UUID;

/**
 * استثنای مربوط به عدم یافتن اعلان در سامانه.
 *
 * <p>در صورتی که اعلانی با شناسه مشخص‌شده در پایگاه داده
 * وجود نداشته باشد، این خطا پرتاب می‌شود.</p>
 *
 * @author communication-team
 * @since 1.0.0
 */
public class NotificationNotFoundException extends RuntimeException {

    /**
     * سازنده با پیام پیش‌فرض بر اساس شناسه اعلان.
     *
     * @param id شناسه یکتای اعلان
     */
    public NotificationNotFoundException(UUID id) {
        super("Notification not found with id: " + id);
    }

    /**
     * سازنده با پیام خطای سفارشی.
     *
     * @param message شرح پیام خطا
     */
    public NotificationNotFoundException(String message) {
        super(message);
    }
}