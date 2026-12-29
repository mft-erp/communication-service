package com.mftplus.communication.exception;

import java.util.UUID;

/**
 * استثنای مربوط به عدم یافتن گفتگو در سامانه.
 *
 * <p>در صورتی که گفتگویی با شناسه مشخص‌شده در پایگاه داده
 * وجود نداشته باشد، این خطا پرتاب می‌شود.</p>
 *
 * @author communication-team
 * @since 1.0.0
 */
public class ConversationNotFoundException extends RuntimeException {

    /**
     * سازنده با پیام پیش‌فرض بر اساس شناسه گفتگو.
     *
     * @param id شناسه یکتای گفتگو
     */
    public ConversationNotFoundException(UUID id) {
        super("Conversation not found with id: " + id);
    }

    /**
     * سازنده با پیام خطای سفارشی.
     *
     * @param message شرح پیام خطا
     */
    public ConversationNotFoundException(String message) {
        super(message);
    }
}