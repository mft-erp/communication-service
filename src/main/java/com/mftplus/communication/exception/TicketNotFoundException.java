package com.mftplus.communication.exception;

import java.util.UUID;

/**
 * خطای اختصاصی در زمان عدم یافتن تیکت
 */
public class TicketNotFoundException extends RuntimeException {

    /**
     * سازنده با پیام متنی دلخواه
     */
    public TicketNotFoundException(String message) {
        super(message);
    }

    /**
     * سازنده با شناسه تیکت
     */
    public TicketNotFoundException(UUID id) {
        super("تیکت با شناسه " + id + " یافت نشد.");
    }

    /**
     * سازنده با شماره اختصاصی تیکت
     */
    public TicketNotFoundException(String ticketNumber, boolean isTicketNumber) {
        super("تیکت با شماره پیگیری " + ticketNumber + " یافت نشد.");
    }
}