package com.mftplus.communication.exception;

import java.util.UUID;

public class MessageNotFoundException extends RuntimeException {

    // سازنده اول : دریافت پیام متنی دلخواه
    public MessageNotFoundException(String message){
        super(message);
    }

    // سازنده دوم : دریافت شناسه یکتا و تولید پیام خطا
    public MessageNotFoundException(UUID id){
        super("Message with id " + id + " not found");
    }
}
