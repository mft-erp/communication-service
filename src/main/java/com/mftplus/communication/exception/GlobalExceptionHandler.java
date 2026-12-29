package com.mftplus.communication.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * این کلاس مدیریت متمرکز استثناهای مربوط به بخش ارتباطات را بر عهده دارد.
 * شامل مدیریت خطاهای پیدا نشدن دسته‌بندی تیکت، تیکت، پاسخ‌های تیکت،
 * تاریخچه تیکت، گفتگوها، اعضای گفتگو، پیام‌ها و اعلان‌ها است.
 * با استفاده از ControllerAdvice، استثناهای ایجادشده در کنترلرها را مدیریت می‌کند.
 *
 * @author communication-team
 * @since 1.0.0
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    // ====================== مدیریت خطاهای دسته‌بندی تیکت ======================

    // مدیریت استثنای پیدا نشدن دسته‌بندی تیکت
    @ExceptionHandler(TicketCategoryNotFoundException.class)
    public String handleTicketCategoryNotFoundException(
            TicketCategoryNotFoundException ex
    ) {
        // تعیین پیام خطای مربوط به دسته‌بندی تیکت
        String message;
        if(ex.getClass().equals(TicketCategoryNotFoundException.class)) {
            message = "No Ticket Category Found";
        }
        return "error";
    }


    // ====================== مدیریت خطاهای تیکت ======================

    // مدیریت استثنای پیدا نشدن تیکت
    @ExceptionHandler(TicketNotFoundException.class)
    public String handleTicketNotFoundException(
            TicketNotFoundException ex
    ) {
        // تعیین پیام خطای مربوط به تیکت
        String message;
        if(ex.getClass().equals(TicketNotFoundException.class)) {
            message = "No Ticket Found";
        }
        return "error";
    }


    // ====================== مدیریت خطاهای پاسخ تیکت ======================

    // مدیریت استثنای پیدا نشدن پاسخ تیکت
    @ExceptionHandler(TicketReplyNotFoundException.class)
    public String handleTicketReplyNotFoundException(
            TicketReplyNotFoundException ex
    ) {
        // تعیین پیام خطای مربوط به پاسخ تیکت
        String message;
        if(ex.getClass().equals(TicketReplyNotFoundException.class)) {
            message = "No Ticket Reply Found";
        }
        return "error";
    }


    // ====================== مدیریت خطاهای تاریخچه تیکت ======================

    // مدیریت استثنای پیدا نشدن تاریخچه تیکت
    @ExceptionHandler(TicketHistoryNotFoundException.class)
    public String handleTicketHistoryNotFoundException(
            TicketHistoryNotFoundException ex
    ) {
        // تعیین پیام خطای مربوط به تاریخچه تیکت
        String message;
        if(ex.getClass().equals(TicketHistoryNotFoundException.class)) {
            message = "No Ticket History Found";
        }
        return "error";
    }


    // ====================== مدیریت خطاهای گفتگو ======================

    // مدیریت استثنای پیدا نشدن گفتگو
    @ExceptionHandler(ConversationNotFoundException.class)
    public String handleConversationNotFoundException(
            ConversationNotFoundException ex
    ) {
        // تعیین پیام خطای مربوط به گفتگو
        String message;
        if(ex.getClass().equals(ConversationNotFoundException.class)) {
            message = "No Conversation Found";
        }
        return "error";
    }


    // ====================== مدیریت خطاهای اعضای گفتگو ======================

    // مدیریت استثنای پیدا نشدن عضو گفتگو
    @ExceptionHandler(ConversationMemberNotFoundException.class)
    public String handleConversationMemberNotFoundException(
            ConversationMemberNotFoundException ex
    ) {
        // تعیین پیام خطای مربوط به عضو گفتگو
        String message;
        if(ex.getClass().equals(ConversationMemberNotFoundException.class)) {
            message = "No Conversation Member Found";
        }
        return "error";
    }


    // ====================== مدیریت خطاهای پیام ======================

    // مدیریت استثنای پیدا نشدن پیام
    @ExceptionHandler(MessageNotFoundException.class)
    public String handleMessageNotFoundException(
            MessageNotFoundException ex
    ) {
        // تعیین پیام خطای مربوط به پیام
        String message;
        if(ex.getClass().equals(MessageNotFoundException.class)) {
            message = "No Message Found";
        }
        return "error";
    }


    // ====================== مدیریت خطاهای اعلان ======================

    // مدیریت استثنای پیدا نشدن اعلان
    @ExceptionHandler(NotificationNotFoundException.class)
    public String handleNotificationNotFoundException(
            NotificationNotFoundException ex
    ) {
        // تعیین پیام خطای مربوط به اعلان
        String message;
        if(ex.getClass().equals(NotificationNotFoundException.class)) {
            message = "No Notification Found";
        }
        return "error";
    }
}