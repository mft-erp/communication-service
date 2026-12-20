package com.mftplus.communication.exception;

import java.util.UUID;

// region کلاس استثنای عدم یافتن دسته‌بندی
public class TicketCategoryNotFoundException extends RuntimeException {

    /**
     * سازنده اول: دریافت پیام خطا به صورت متنی
     */
    public TicketCategoryNotFoundException(String message) {
        super(message);
    }

    /**
     * سازنده دوم: دریافت شناسه UUID و تولید خودکار پیام خطا
     */
    public TicketCategoryNotFoundException(UUID id) {
        super("TicketCategory with id " + id + " not found");
    }
}
// endregion