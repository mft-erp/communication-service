package com.mftplus.communication.exception;

import java.util.UUID;

public class TicketNotFoundException extends RuntimeException {

    // سازنده دریافت پیام خطای اختصاصی
    public TicketNotFoundException(String message) {
        super(message);
    }

    // سازنده دریافت شناسه تیکت
    public TicketNotFoundException(UUID id) {
        super("Ticket with id " + id + " not found");
    }
}