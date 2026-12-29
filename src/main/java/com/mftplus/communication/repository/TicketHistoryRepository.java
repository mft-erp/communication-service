package com.mftplus.communication.repository;

import com.mftplus.communication.model.TicketHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * ریپازیتوری تاریخچه تیکت‌ها.
 *
 * <p>
 * این ریپازیتوری وظیفه دسترسی به سوابق و رویدادهای مربوط به تیکت‌ها
 * را در جدول ticket_histories بر عهده دارد.
 * </p>
 */
@Repository
public interface TicketHistoryRepository extends JpaRepository<TicketHistory, UUID> {

    /**
     * دریافت تمام سوابق یک تیکت به ترتیب زمان وقوع،
     * از قدیمی‌ترین رویداد به جدیدترین رویداد.
     *
     * @param ticketId شناسه تیکت
     * @return فهرست تاریخچه‌های مربوط به تیکت
     */
    List<TicketHistory> findAllByTicket_IdOrderByOccurredAtAsc(UUID ticketId);

    /**
     * دریافت آخرین رویداد ثبت‌شده برای یک تیکت.
     *
     * <p>
     * ممکن است یک تیکت هنوز هیچ سابقه‌ای نداشته باشد؛
     * بنابراین برای دریافت یک رکورد از Optional استفاده می‌کنیم.
     * </p>
     *
     * @param ticketId شناسه تیکت
     * @return آخرین سابقه تیکت در صورت وجود
     */
    Optional<TicketHistory> findFirstByTicket_IdOrderByOccurredAtDesc(UUID ticketId);

    /**
     * دریافت سوابق عملیاتی که توسط یک کاربر انجام شده‌اند.
     *
     * @param actorUserId شناسه کاربر انجام‌دهنده عملیات
     * @return فهرست سوابق ثبت‌شده توسط کاربر
     */
    List<TicketHistory> findByActorUserId(UUID actorUserId);
}