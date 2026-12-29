package com.mftplus.communication.repository;

import com.mftplus.communication.model.TicketReply;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * ریپازیتوری مربوط به پاسخ‌های تیکت (TicketReply).
 *
 * <p>این اینترفیس وظیفه تعامل با جدول ticket_replies را بر عهده دارد
 * و امکان دریافت پاسخ‌های تیکت به ترتیب زمانی، یافتن آخرین پاسخ با Optional،
 * و جستجوی پاسخ‌های کاربران را فراهم می‌کند.</p>
 */
@Repository
public interface TicketReplyRepository extends JpaRepository<TicketReply, UUID> {

    /**
     * دریافت تمام پاسخ‌های یک تیکت به ترتیب زمان ارسال (صعودی).
     * برای نمایش روند مکالمات تیکت از اولین پاسخ تا جدیدترین.
     *
     * @param ticketId شناسه تیکت
     * @return لیست پاسخ‌های مرتب‌شده
     */
    List<TicketReply> findAllByTicket_IdOrderByRepliedAtAsc(UUID ticketId);

    /**
     * دریافت آخرین پاسخ ثبت‌شده روی یک تیکت خاص.
     * برای اینکه بفهمیم آخرین پاسخ توسط چه کسی و در چه زمانی ارسال شده است.
     * به دلیل احتمال نبود هیچ پاسخی روی تیکت، خروجی به صورت Optional تعریف شده است.
     *
     * @param ticketId شناسه تیکت
     * @return یک Optional شامل آخرین پاسخ تیکت در صورت وجود
     */
    Optional<TicketReply> findFirstByTicket_IdOrderByRepliedAtDesc(UUID ticketId);

    /**
     * دریافت تمام پاسخ‌های ثبت‌شده توسط یک کاربر خاص (پشتیبان یا کاربر عادی).
     *
     * @param senderUserId شناسه کاربر ارسال‌کننده
     * @return لیست پاسخ‌های ارسال‌شده توسط آن کاربر
     */
    List<TicketReply> findBySenderUserId(UUID senderUserId);

    /**
     * شمارش تعداد کل پاسخ‌های ثبت‌شده روی یک تیکت.
     *
     * @param ticketId شناسه تیکت
     * @return تعداد پاسخ‌های تیکت
     */
    long countByTicket_Id(UUID ticketId);
}