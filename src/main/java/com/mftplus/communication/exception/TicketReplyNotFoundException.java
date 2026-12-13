package com.mftplus.communication.exception;


import java.util.UUID;

public class TicketReplyNotFoundException extends RuntimeException {

    // سازنده اول: دریافت پیام سفارشی متنی
    public TicketReplyNotFoundException(String message) {
        super(message);
    }

    // سازنده دوم: دریافت شناسه یکتا و تولید خودکار متن خطا
    public TicketReplyNotFoundException(UUID id) {
        super("Ticket reply with id " + id + " not found");
    }
}
