package com.mftplus.communication.exception;

import java.util.UUID;

public class NotificationNotFoundException extends RuntimeException{

    // سازنده دریافت پیام خطای اختصاصی
    public NotificationNotFoundException(String message) {
        super(message);
    }

    // سازنده دریافت شناسه اعلان
    public NotificationNotFoundException(UUID id) {
        super("Notification with id " + id + " not found");
    }
}
