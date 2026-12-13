package com.mftplus.communication.exception;

import java.util.UUID;

public class TicketCategoryNotFoundException extends RuntimeException {

    // سازنده بر اساس متن پیام دلخواه
    public TicketCategoryNotFoundException(String message) {
        super(message);
    }

    // سازنده بر اساس شناسه دسته‌بندی تیکت
    public TicketCategoryNotFoundException(UUID id) {
        super("Ticket category not found with id: " + id);
    }
}
