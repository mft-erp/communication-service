package com.mftplus.communication.service;

import com.mftplus.communication.dto.PageResponse;
import com.mftplus.communication.dto.request.TicketCategoryRequest;
import com.mftplus.communication.dto.response.TicketCategoryResponse;
import com.mftplus.communication.exception.TicketCategoryNotFoundException;
import com.mftplus.communication.mapper.TicketCategoryMapper;
import com.mftplus.communication.model.TicketCategory;
import com.mftplus.communication.repository.TicketCategoryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت دسته‌بندی تیکت‌ها.
 *
 * <p>این کلاس وظیفه انجام عملیات تجاری، ذخیره‌سازی، ویرایش، حذف نرم
 * و جستجوی دسته‌بندی‌های تیکت را بر عهده دارد.</p>
 *
 * @author communication-team
 * @since 1.0.0
 */
@Service
@Transactional
public class TicketCategoryService {

    private final TicketCategoryRepository repository;
    private final TicketCategoryMapper mapper;

    public TicketCategoryService(
            TicketCategoryRepository repository,
            TicketCategoryMapper mapper
    ) {
        this.repository = repository;
        this.mapper = mapper;
    }

    // region CRUD METHODS

    /**
     * ایجاد یک دسته‌بندی تیکت جدید.
     *
     * @param request اطلاعات دسته‌بندی جدید
     * @return دسته‌بندی ایجادشده
     */
    public TicketCategoryResponse create(TicketCategoryRequest request) {
        TicketCategory category = mapper.toEntity(request);
        TicketCategory saved = repository.saveAndFlush(category);
        return mapper.toDto(saved);
    }

    /**
     * ذخیره‌سازی گروهی دسته‌بندی‌ها.
     *
     * @param categories لیست موجودیت‌های دسته‌بندی
     * @return لیست دسته‌بندی‌های ذخیره‌شده
     */
    public List<TicketCategoryResponse> saveAll(Iterable<TicketCategory> categories) {
        List<TicketCategory> saved = repository.saveAll(categories);
        return mapper.toResponseList(saved);
    }

    /**
     * به‌روزرسانی اطلاعات یک دسته‌بندی تیکت.
     *
     * @param id شناسه دسته‌بندی
     * @param request اطلاعات جدید دسته‌بندی
     * @return دسته‌بندی به‌روزرسانی‌شده
     */
    public TicketCategoryResponse update(UUID id, TicketCategoryRequest request) {
        TicketCategory category = getTicketCategory(id);

        category.setTitle(request.title());
        category.setDescription(request.description());

        TicketCategory updated = repository.saveAndFlush(category);
        return mapper.toDto(updated);
    }

    /**
     * به‌روزرسانی گروهی دسته‌بندی‌ها.
     *
     * @param categories لیست دسته‌بندی‌ها
     * @return لیست دسته‌بندی‌های ذخیره‌شده
     */
    public List<TicketCategoryResponse> updateAll(Iterable<TicketCategory> categories) {
        List<TicketCategory> updated = repository.saveAll(categories);
        return mapper.toResponseList(updated);
    }

    /**
     * حذف نرم (Soft Delete) یک دسته‌بندی تیکت بر اساس شناسه.
     *
     * @param id شناسه دسته‌بندی
     */
    public void deleteById(UUID id) {
        TicketCategory category = getTicketCategory(id);
        category.setDeleted(true);
        category.setDeletedAt(Instant.now());
        repository.saveAndFlush(category);
    }

    /**
     * حذف نرم گروهی از دسته‌بندی‌ها بر اساس شناسه‌ها.
     *
     * @param ids لیست شناسه‌های دسته‌بندی‌ها
     */
    public void deleteAllById(Iterable<UUID> ids) {
        for (UUID id : ids) {
            TicketCategory category = getTicketCategory(id);
            category.setDeleted(true);
            category.setDeletedAt(Instant.now());
            repository.saveAndFlush(category);
        }
    }
     /**
     * جستجوی دسته‌بندی تیکت بر اساس شناسه.
     *
     * @param id شناسه دسته‌بندی
     * @return اطلاعات دسته‌بندی
     */
    @Transactional(readOnly = true)
    public TicketCategoryResponse findById(UUID id) {
        return mapper.toDto(getTicketCategory(id));
    }

    /**
     * دریافت لیست صفحه‌بندی‌شده کلیه دسته‌بندی‌ها.
     *
     * @param page شماره صفحه
     * @param size تعداد در هر صفحه
     * @return صفحه نتایج دسته‌بندی‌ها
     */
    @Transactional(readOnly = true)
    public PageResponse<TicketCategoryResponse> findAllPagging(int page, int size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").ascending()
        );

        Page<TicketCategory> categories = repository.findAll(pageable);

        return PageResponse.from(
                categories.map(mapper::toDto)
        );
    }

    // endregion

    // region QUERY METHODS

    /**
     * جستجوی دسته‌بندی‌ها بر اساس عنوان به‌صورت صفحه‌بندی‌شده.
     *
     * @param title عنوان دسته‌بندی
     * @param page شماره صفحه
     * @param size تعداد رکورد
     * @return صفحه نتایج
     */
    @Transactional(readOnly = true)
    public PageResponse<TicketCategoryResponse> findAllByTitleContainingIgnoreCase(
            String title,
            int page,
            int size
    ) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("title").ascending()
        );

        Page<TicketCategory> categories = repository.findAllByTitleContainingIgnoreCase(
                title,
                pageable
        );

        return PageResponse.from(
                categories.map(mapper::toDto)
        );
    }

    // endregion

    // region PRIVATE HELPER METHODS

    /**
     * متد کمکی برای دریافت موجودیت دسته‌بندی و پرتاب استثنا در صورت یافت نشدن.
     *
     * @param id شناسه دسته‌بندی
     * @return موجودیت دسته‌بندی
     */
    private TicketCategory getTicketCategory(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new TicketCategoryNotFoundException(id));
    }

    // endregion
}