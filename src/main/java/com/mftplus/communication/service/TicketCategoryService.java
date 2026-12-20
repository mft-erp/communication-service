package com.mftplus.communication.service;

import com.mftplus.communication.exception.TicketCategoryNotFoundException;
import com.mftplus.communication.model.TicketCategory;
import com.mftplus.communication.repository.TicketCategoryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class TicketCategoryService {

    // ==================== تزریق وابستگی صریح (Constructor Injection) ====================

    private final TicketCategoryRepository repository;

    public TicketCategoryService(TicketCategoryRepository repository) {
        this.repository = repository;
    }

    // ==================== متدهای ثبت و تغییر داده (Write) ====================

    /**
     * ثبت دسته‌بندی جدید با پاک‌سازی عنوان و بررسی عدم تکراری بودن
     */
    @Transactional
    public TicketCategory save(TicketCategory ticketCategory) {
        String cleanTitle = ticketCategory.getTitle().strip();
        checkDuplicateTitle(cleanTitle, null);
        ticketCategory.setTitle(cleanTitle);
        return repository.save(ticketCategory);
    }

    /**
     * ویرایش کامل اطلاعات یک دسته‌بندی
     */
    @Transactional
    public TicketCategory update(UUID id, TicketCategory updatedCategory) {
        TicketCategory existingCategory = getCategory(id);

        String cleanTitle = updatedCategory.getTitle().strip();
        checkDuplicateTitle(cleanTitle, id);
        existingCategory.setTitle(cleanTitle);
        existingCategory.setDescription(updatedCategory.getDescription());

        return repository.saveAndFlush(existingCategory);
    }

    /**
     * به‌روزرسانی گروهی دسته‌بندی‌ها
     */
    @Transactional
    public List<TicketCategory> updateAll(List<TicketCategory> categories) {
        return repository.saveAllAndFlush(categories);
    }

    // ==================== متدهای حذف (Delete) ====================

    /**
     * حذف یک دسته‌بندی با شناسه
     */
    @Transactional
    public void deleteById(UUID id) {
        TicketCategory category = getCategory(id);
        repository.delete(category);
    }

    /**
     * حذف گروهی دسته‌بندی‌ها با لیستی از شناسه‌ها
     */
    @Transactional
    public void deleteAllById(List<UUID> ids) {
        repository.deleteAllById(ids);
    }

    // ==================== متدهای واکشی و جست‌وجو (Read) ====================

    /**
     * دریافت یک دسته‌بندی با شناسه و پرتاب خطا در صورت پیدا نشدن
     */
    public TicketCategory getCategory(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new TicketCategoryNotFoundException(id));
    }

    /**
     * همانند getCategory برای هماهنگی با نام‌گذاری findById
     */
    public TicketCategory findById(UUID id) {
        return getCategory(id);
    }

    /**
     * دریافت لیست همه دسته‌بندی‌ها
     */
    public List<TicketCategory> findAll() {
        return repository.findAll();
    }

    /**
     * جست‌وجوی دقیق دسته‌بندی بر اساس عنوان
     */
    public TicketCategory findByTitle(String title) {
        return repository.findByTitle(title)
                .orElseThrow(() -> new TicketCategoryNotFoundException("TicketCategory with title '" + title + "' not found"));
    }

    /**
     * بررسی وجود عنوان در دیتابیس (خروجی true یا false)
     */
    public boolean existsByTitle(String title) {
        return repository.existsByTitle(title);
    }

    /**
     * جست‌وجوی متنی عنوان بدون حساسیت به بزرگی و کوچکی حروف
     */
    public List<TicketCategory> findAllByTitleContainingIgnoreCase(String title) {
        return repository.findAllByTitleContainingIgnoreCase(title);
    }

    /**
     * جست‌وجوی متنی عنوان همراه با صفحه‌بندی
     */
    public Page<TicketCategory> findAllByTitleContainingIgnoreCase(String title, Pageable pageable) {
        return repository.findAllByTitleContainingIgnoreCase(title, pageable);
    }
    // ==================== متد کمکی اعتبارسنجی (Validation Helper) ====================

    /**
     * بررسی تکراری نبودن عنوان؛ در ویرایش اگر رکورد پیدا شده خودش باشد خطا نمی‌گیرد
     */
    private void checkDuplicateTitle(String title, UUID currentId) {
        repository.findByTitle(title).ifPresent(existing -> {
            if (currentId == null || !existing.getId().equals(currentId)) {
                throw new IllegalArgumentException("دسته‌بندی با عنوان '" + title + "' قبلاً ثبت شده است.");
            }
        });
    }
}