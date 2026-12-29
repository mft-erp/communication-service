package com.mftplus.communication.repository;

import com.mftplus.communication.model.TicketCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * ریپازیتوری دسته‌بندی تیکت‌ها (TicketCategory).
 *
 * <p>این اینترفیس وظیفه تعامل با جدول ticket_category_tbl را بر عهده دارد
 * و امکاناتی مانند جستجوی عنوان یکتا، اعتبارسنجی تکراری نبودن و جستجوی متنی به همراه صفحه‌بندی را فراهم می‌کند.</p>
 */
@Repository
public interface TicketCategoryRepository extends JpaRepository<TicketCategory, UUID> {

    /**
     * یافتن یک دسته‌بندی بر اساس عنوان دقیق آن.
     * خروجی به صورت Optional است تا در صورت نبود دسته‌بندی، جلوی خطای NullPointerException گرفته شود.
     *
     * @param title عنوان دقیق دسته‌بندی
     * @return دسته‌بندی پیدا شده در قالب Optional
     */
    Optional<TicketCategory> findByTitle(String title);

    /**
     * بررسی وجود داشتن یک دسته‌بندی با این عنوان دقیق.
     * مناسب برای اعتبارسنجی هنگام ایجاد یا ویرایش دسته‌بندی تکراری.
     *
     * @param title عنوان دسته‌بندی
     * @return در صورت وجود مقدار true برمی‌گرداند
     */
    boolean existsByTitle(String title);

    /**
     * جستجوی دسته‌بندی‌هایی که عنوان آن‌ها شامل عبارت داده‌شده باشد (بدون حساسیت به حروف کوچک و بزرگ).
     *
     * @param title متن جستجو
     * @return لیست دسته‌بندی‌های منطبق
     */
    List<TicketCategory> findAllByTitleContainingIgnoreCase(String title);

    /**
     * جستجوی دسته‌بندی‌ها بر اساس عنوان به صورت صفحه‌بندی‌شده (Paging).
     *
     * @param title متن جستجو
     * @param pageable اطلاعات صفحه‌بندی و مرتب‌سازی
     * @return یک صفحه از دسته‌بندی‌های منطبق
     */
    Page<TicketCategory> findAllByTitleContainingIgnoreCase(String title, Pageable pageable);
}