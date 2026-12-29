package com.mftplus.communication.repository;

import com.mftplus.communication.enums.TicketPriority;
import com.mftplus.communication.enums.TicketStatus;
import com.mftplus.communication.model.Ticket;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * ریپازیتوری مربوط به تیکت‌ها (Ticket).
 *
 * <p>این اینترفیس وظیفه تعامل با جدول tickets را دارد و امکان
 * جستجوی شماره تیکت، دریافت تیکت‌های کاربر، فیلتر بر اساس وضعیت
 * و اولویت و گزارش‌گیری روی تیکت‌ها را فراهم می‌کند.</p>
 */
@Repository
public interface TicketRepository extends JpaRepository<Ticket, UUID> {

    /**
     * یافتن تیکت بر اساس شماره اختصاصی آن.
     * به دلیل احتمال عدم تطابق یا اشتباه بودن شماره واردشده، خروجی به صورت Optional تعریف شده است.
     *
     * @param ticketNumber شماره تیکت (مثلاً TCK-10024)
     * @return یک Optional شامل اطلاعات تیکت در صورت یافتن
     */
    Optional<Ticket> findByTicketNumber(String ticketNumber);

    /**
     * بررسی وجود داشتن تیکتی با شماره داده‌شده.
     * برای جلوگیری از ثبت تیکت تکراری در زمان شماره‌گذاری.
     *
     * @param ticketNumber شماره تیکت
     * @return مقدار true اگر از قبل وجود داشته باشد
     */
    boolean existsByTicketNumber(String ticketNumber);

    /**
     * دریافت تیکت‌های ثبت‌شده توسط یک کاربر خاص با پشتیبانی از صفحه‌بندی.
     *
     * @param requesterUserId شناسه کاربر درخواست‌کننده
     * @param pageable تنظیمات صفحه‌بندی و ترتیب
     * @return صفحه‌ای از تیکت‌های کاربر
     */
    Page<Ticket> findAllByRequesterUserId(UUID requesterUserId, Pageable pageable);

    /**
     * دریافت تیکت‌های واگذارشده به یک کارشناس یا اپراتور خاص با صفحه‌بندی.
     *
     * @param assignedToUserId شناسه کارشناس پشتیبانی
     * @param pageable تنظیمات صفحه‌بندی و ترتیب
     * @return صفحه‌ای از تیکت‌های در دست اقدام کارشناس
     */
    Page<Ticket> findAllByAssignedToUserId(UUID assignedToUserId, Pageable pageable);

    /**
     * دریافت تمام تیکت‌های مربوط به یک دپارتمان خاص با صفحه‌بندی.
     *
     * @param departmentId شناسه دپارتمان
     * @param pageable تنظیمات صفحه‌بندی
     * @return صفحه‌ای از تیکت‌های دپارتمان
     */
    Page<Ticket> findAllByDepartmentId(UUID departmentId, Pageable pageable);

    /**
     * دریافت تمام تیکت‌ها بر اساس وضعیت کنونی تیکت (مثل OPEN، IN_PROGRESS و غیره).
     *
     * @param status وضعیت تیکت
     * @param pageable تنظیمات صفحه‌بندی
     * @return صفحه‌ای از تیکت‌های دارای وضعیت مورد نظر
     */
    Page<Ticket> findAllByStatus(TicketStatus status, Pageable pageable);

    /**
     * دریافت تمام تیکت‌های مربوط به یک دسته‌بندی خاص.
     *
     * @param categoryId شناسه دسته‌بندی تیکت
     * @param pageable تنظیمات صفحه‌بندی
     * @return صفحه‌ای از تیکت‌های مرتبط با دسته‌بندی
     */
    Page<Ticket> findAllByCategory_Id(UUID categoryId, Pageable pageable);

    /**
     * جستجوی تیکت‌های یک کاربر بر اساس وضعیت خاص (مثلاً نمایش فقط تیکت‌های باز کاربر).
     *
     * @param requesterUserId شناسه کاربر
     * @param status وضعیت تیکت
     * @param pageable تنظیمات صفحه‌بندی
     * @return صفحه‌ای از تیکت‌های فیلترشده
     */
    Page<Ticket> findAllByRequesterUserIdAndStatus(UUID requesterUserId, TicketStatus status, Pageable pageable);

    /**
     * دریافت تیکت‌های یک کارشناس بر اساس وضعیت مشخص.
     *
     * @param assignedToUserId شناسه کارشناس
     * @param status وضعیت تیکت
     * @param pageable تنظیمات صفحه‌بندی
     * @return صفحه‌ای از تیکت‌های فیلترشده
     */
    Page<Ticket> findAllByAssignedToUserIdAndStatus(UUID assignedToUserId, TicketStatus status, Pageable pageable);

    /**
     * شمارش تیکت‌های در انتظار بررسی یا باز برای یک کارشناس.
     *
     * @param assignedToUserId شناسه کارشناس
     * @param status وضعیت مد نظر (مثلاً ASSIGNED یا IN_PROGRESS)
     * @return تعداد تیکت‌ها
     */
    long countByAssignedToUserIdAndStatus(UUID assignedToUserId, TicketStatus status);
}