package com.mftplus.communication.exception;

import java.util.UUID;

/**
 * استثنای مربوط به عدم یافتن عضو گفتگو در سامانه.
 *
 * <p>در صورتی که عضو گفتگویی با شناسه مشخص‌شده در پایگاه داده
 * وجود نداشته باشد، این خطا پرتاب می‌شود.</p>
 *
 * @author communication-team
 * @since 1.0.0
 */
public class ConversationMemberNotFoundException extends RuntimeException {

    /**
     * سازنده با پیام پیش‌فرض بر اساس شناسه عضو گفتگو.
     *
     * @param id شناسه یکتای عضو گفتگو
     */
    public ConversationMemberNotFoundException(UUID id) {
        super("Conversation member not found with id: " + id);
    }

    /**
     * سازنده با پیام خطای سفارشی.
     *
     * @param message شرح پیام خطا
     */
    public ConversationMemberNotFoundException(String message) {
        super(message);
    }
}