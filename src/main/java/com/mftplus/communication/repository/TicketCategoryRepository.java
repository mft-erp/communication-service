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
 * ریپازیتوری دسته‌بندی تیکت‌ها.
 * دسترسی به داده‌های TicketCategory را با Spring Data JPA فراهم می‌کند.
 */
@Repository
public interface TicketCategoryRepository extends JpaRepository<TicketCategory, UUID> {

    /**
     * یک دسته‌بندی را بر اساس عنوان دقیق پیدا می‌کند.
     * اگر پیدا نشود، نتیجه خالی خواهد بود.
     */
    Optional<TicketCategory> findByTitle(String title);

    /**
     * بررسی می‌کند آیا دسته‌بندی‌ای با عنوان دقیقاً برابر وجود دارد یا نه.
     */
    boolean existsByTitle(String title);

    /**
     * دسته‌بندی‌هایی را پیدا می‌کند که عنوانشان شامل متن داده‌شده باشد،
     * بدون حساسیت به بزرگی و کوچکی حروف.
     */
    List<TicketCategory> findAllByTitleContainingIgnoreCase(String title);

    /**
     * همان جستجوی شامل متن را به صورت صفحه‌بندی‌شده انجام می‌دهد.
     */
    Page<TicketCategory> findAllByTitleContainingIgnoreCase(
            String title,
            Pageable pageable
    );
}