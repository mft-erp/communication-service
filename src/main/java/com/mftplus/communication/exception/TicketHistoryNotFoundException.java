package com.mftplus.communication.exception;


import java.util.UUID;

public class TicketHistoryNotFoundException extends RuntimeException {

    // سازنده اول: دریافت پیام متنی دلخواه
    public TicketHistoryNotFoundException(String message) {
        super(message);
    }

    // سازنده دوم: دریافت شناسه یکتا و تولید خودکار پیام خطا
    public TicketHistoryNotFoundException(UUID id) {
        super("Ticket history with id " + id + " not found");
    }
}