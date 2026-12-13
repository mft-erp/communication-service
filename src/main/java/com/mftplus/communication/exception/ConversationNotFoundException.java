package com.mftplus.communication.exception;

import java.util.UUID;

public class ConversationNotFoundException extends RuntimeException {

    // سازنده اول: دریافت پیام متنی دلخواه
    public ConversationNotFoundException(String message) {
        super(message);
    }

    // سازنده دوم: دریافت شناسه یکتا و تولید خودکار پیام استاندارد
    public ConversationNotFoundException(UUID id) {
        super("Conversation with id " + id + " not found");
    }
}
