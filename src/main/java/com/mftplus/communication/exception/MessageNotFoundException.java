package com.mftplus.communication.exception;

import java.util.UUID;

/**
 * استثنای مربوط به عدم یافتن پیام در سامانه.
 *
 * <p>در صورتی که پیامی با شناسه مشخص‌شده در پایگاه داده
 * وجود نداشته باشد، این خطا پرتاب می‌شود.</p>
 *
 * @author communication-team
 * @since 1.0.0
 */
public class MessageNotFoundException extends RuntimeException {

    /**
     * سازنده با پیام پیش‌فرض بر اساس شناسه پیام.
     *
     * @param id شناسه یکتای پیام
     */
    public MessageNotFoundException(UUID id) {
        super("Message not found with id: " + id);
    }

    /**
     * سازنده با پیام خطای سفارشی.
     *
     * @param message شرح پیام خطا
     */
    public MessageNotFoundException(String message) {
        super(message);
    }
}