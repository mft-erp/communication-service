package com.mftplus.communication.exception;

import java.util.UUID;

public class ConversationMemberNotFoundException extends RuntimeException{

    // سازنده اول : دریافت پیام متنی دلخواه
    public ConversationMemberNotFoundException(String message) {
        super(message);
    }

    // سازنده دوم : دریافت شناسه یکتا و تولید پیام خطا (UUID)
    public ConversationMemberNotFoundException(UUID id){
        super("Conversation member with " + id + " not found");
    }
}
