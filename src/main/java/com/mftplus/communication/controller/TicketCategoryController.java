package com.mftplus.communication.controller;

import com.mftplus.communication.model.TicketCategory;
import com.mftplus.communication.service.TicketCategoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/ticket-categories")
public class TicketCategoryController {

    // ==================== تزریق وابستگی صریح (Constructor Injection) ====================

    private final TicketCategoryService ticketCategoryService;

    public TicketCategoryController(TicketCategoryService ticketCategoryService) {
        this.ticketCategoryService = ticketCategoryService;
    }

    // ==================== متدهای ثبت و تغییر داده (Write / CUD) ====================

    /**
     * ایجاد یک دسته‌بندی جدید
     */
    @PostMapping
    public ResponseEntity<TicketCategory> createTicketCategory(@RequestBody TicketCategory ticketCategory) {
        TicketCategory savedCategory = ticketCategoryService.save(ticketCategory);
        return new ResponseEntity<>(savedCategory, HttpStatus.CREATED);
    }

    /**
     * ویرایش کامل اطلاعات یک دسته‌بندی با شناسه
     */
    @PutMapping("/{id}")
    public ResponseEntity<TicketCategory> updateTicketCategory(
            @PathVariable UUID id,
            @RequestBody TicketCategory updatedCategory) {
        TicketCategory result = ticketCategoryService.update(id, updatedCategory);
        return ResponseEntity.ok(result);
    }

    /**
     * به‌روزرسانی گروهی دسته‌بندی‌ها
     */
    @PutMapping("/batch")
    public ResponseEntity<List<TicketCategory>> updateAllTicketCategories(@RequestBody List<TicketCategory> categories) {
        List<TicketCategory> result = ticketCategoryService.updateAll(categories);
        return ResponseEntity.ok(result);
    }

    /**
     * حذف یک دسته‌بندی با شناسه
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicketCategory(@PathVariable UUID id) {
        ticketCategoryService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * حذف گروهی دسته‌بندی‌ها با لیستی از شناسه‌ها
     */
    @DeleteMapping("/batch")
    public ResponseEntity<Void> deleteAllById(@RequestBody List<UUID> ids) {
        ticketCategoryService.deleteAllById(ids);
        return ResponseEntity.noContent().build();
    }

    // ==================== متدهای واکشی و جست‌وجو (Read) ====================

    /**
     * دریافت لیست تمام دسته‌بندی‌ها
     */
    @GetMapping
    public ResponseEntity<List<TicketCategory>> getAllTicketCategories() {
        List<TicketCategory> categories = ticketCategoryService.findAll();
        return ResponseEntity.ok(categories);
    }

    /**
     * دریافت اطلاعات یک دسته‌بندی خاص با شناسه یکتا
     */
    @GetMapping("/{id}")
    public ResponseEntity<TicketCategory> getTicketCategoryById(@PathVariable UUID id) {
        // اگر نام متد در سرویس شما getCategory است، از آن استفاده کنید
        TicketCategory category = ticketCategoryService.findById(id);
        return ResponseEntity.ok(category);
    }

    /**
     * جست‌وجوی دقیق دسته‌بندی بر اساس عنوان (Title)
     */
    @GetMapping("/by-title")
    public ResponseEntity<TicketCategory> getTicketCategoryByTitle(@RequestParam String title) {
        TicketCategory category = ticketCategoryService.findByTitle(title);
        return ResponseEntity.ok(category);
    }

    /**
     * بررسی وجود داشتن دسته‌بندی با این عنوان (true یا false)
     */
    @GetMapping("/exists-by-title")
    public ResponseEntity<Boolean> existsByTitle(@RequestParam String title) {
        boolean exists = ticketCategoryService.existsByTitle(title);
        return ResponseEntity.ok(exists);
    }
     /**
     * جست‌وجوی متنی در عنوان دسته‌بندی‌ها بدون حساسیت به حروف بزرگ/کوچک
     */
    @GetMapping("/search")
    public ResponseEntity<List<TicketCategory>> searchByTitle(@RequestParam String title) {
        List<TicketCategory> categories = ticketCategoryService.findAllByTitleContainingIgnoreCase(title);
        return ResponseEntity.ok(categories);
    }

    /**
     * جست‌وجوی متنی عنوان‌ها همراه با صفحه‌بندی (Pagination)
     */
    @GetMapping("/search/page")
    public ResponseEntity<Page<TicketCategory>> searchByTitlePaged(
            @RequestParam String title,
            Pageable pageable) {
        Page<TicketCategory> pagedCategories = ticketCategoryService.findAllByTitleContainingIgnoreCase(title, pageable);
        return ResponseEntity.ok(pagedCategories);
    }
}