package com.mftplus.communication.service;

import com.mftplus.communication.dto.request.ConversationRequest;
import com.mftplus.communication.dto.response.ConversationResponse;
import com.mftplus.communication.dto.PageResponse;
import com.mftplus.communication.enums.ConversationType;
import com.mftplus.communication.exception.ConversationNotFoundException;
import com.mftplus.communication.mapper.ConversationMapper;
import com.mftplus.communication.model.Conversation;
import com.mftplus.communication.repository.ConversationRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت مکالمات و اتاق‌های گفتگو (Conversation).
 *
 * <p>این سرویس عملیات ایجاد، به‌روزرسانی، حذف نرم و انواع جستجوهای
 * مکالمات را طبق استانداردهای پروژه مدیریت می‌کند.</p>
 */
@Service
@Slf4j
public class ConversationService {

    private final ConversationRepository conversationRepository;
    private final ConversationMapper conversationMapper;

    /**
     * تزریق وابستگی‌ها از طریق سازنده (Constructor Injection).
     */
    public ConversationService(ConversationRepository conversationRepository,
                               ConversationMapper conversationMapper) {
        this.conversationRepository = conversationRepository;
        this.conversationMapper = conversationMapper;
    }

    // =========================================================================
    // Create & Update (نوشتن و ایجاد)
    // =========================================================================

    /**
     * ایجاد یک مکالمه جدید.
     *
     * @param request اطلاعات درخواست ایجاد مکالمه
     * @param creatorUserId شناسه کاربری که مکالمه را ایجاد می‌کند
     * @return اطلاعات مکالمه ایجادشده
     */
    @Transactional
    public ConversationResponse create(ConversationRequest request, UUID creatorUserId) {
        log.info("Creating new conversation with title: '{}', type: '{}' by user: {}",
                request.title(), request.type(), creatorUserId);

        Conversation conversation = conversationMapper.toEntity(request);
        conversation.setCreatedByUserId(creatorUserId);

        Conversation savedConversation = conversationRepository.save(conversation);
        log.info("Conversation created successfully with id: {}", savedConversation.getId());

        return conversationMapper.toDto(savedConversation);
    }

    /**
     * ویرایش اطلاعات مکالمه (مانند تغییر عنوان مکالمه).
     *
     * @param id شناسه یکتای مکالمه
     * @param request اطلاعات جدید
     * @return اطلاعات به‌روزرسانی‌شده مکالمه
     */
    @Transactional
    public ConversationResponse update(UUID id, ConversationRequest request) {
        log.info("Updating conversation with id: {}", id);

        Conversation conversation = getConversationEntity(id);

        // به‌روزرسانی فیلدها در صورت تغییر
        if (request.title() != null && !request.title().isBlank()) {
            conversation.setTitle(request.title());
        }
        if (request.type() != null) {
            conversation.setType(request.type());
        }

        Conversation updatedConversation = conversationRepository.save(conversation);
        log.info("Conversation updated successfully with id: {}", id);

        return conversationMapper.toDto(updatedConversation);
    }

    // =========================================================================
    // Read (کوئری‌ها و جستجوها)
    // =========================================================================

    /**
     * دریافت اطلاعات یک مکالمه بر اساس شناسه.
     *
     * @param id شناسه یکتای مکالمه
     * @return پاسخ حاوی مشخصات مکالمه
     */
    @Transactional(readOnly = true)
    public ConversationResponse findById(UUID id) {
        log.debug("Fetching conversation with id: {}", id);
        Conversation conversation = getConversationEntity(id);
        return conversationMapper.toDto(conversation);
    }

    /**
     * دریافت تمام مکالمات به صورت صفحه‌بندی‌شده.
     *
     * @param pageable اطلاعات صفحه‌بندی و مرتب‌سازی
     * @return صفحه خروجی مکالمات
     */
    @Transactional(readOnly = true)
    public PageResponse<ConversationResponse> findAll(Pageable pageable) {
        log.debug("Fetching conversations with pagination: {}", pageable);
        Page<ConversationResponse> page = conversationRepository.findAll(pageable)
                .map(conversation -> conversationMapper.toDto(conversation));
        return PageResponse.from(page);
    }

    /**
     * دریافت لیست مکالماتی که توسط یک کاربر ایجاد شده‌اند.
     *
     * @param createdByUserId شناسه کاربر ایجادکننده
     * @return لیست مکالمات
     */
    @Transactional(readOnly = true)
    public List<ConversationResponse> findByCreatedByUserId(UUID createdByUserId) {
        log.debug("Fetching conversations created by user: {}", createdByUserId);
        return conversationRepository.findByCreatedByUserId(createdByUserId).stream()
                .map(conversation -> conversationMapper.toDto(conversation))
                .toList();
    }

    /**
     * فیلتر مکالمات بر اساس نوع مکالمه (DIRECT یا GROUP).
     *
     * @param type نوع مکالمه
     * @return لیست مکالمات متناظر
     */
    @Transactional(readOnly = true)
    public List<ConversationResponse> findByType(ConversationType type) {
        log.debug("Fetching conversations with type: {}", type);
        return conversationRepository.findByType(type).stream()
                .map(conversation -> conversationMapper.toDto(conversation))
                .toList();
    }

    /**
     * جستجوی مکالمات بر اساس بخشی از عنوان.
     *
     * @param title عنوان مورد جستجو
     * @return لیست مکالمات پیدا شده
     */
    @Transactional(readOnly = true)
    public List<ConversationResponse> searchByTitle(String title) {
        log.debug("Searching conversations with title containing: {}", title);
        return conversationRepository.findByTitleContainingIgnoreCase(title).stream()
                .map(conversation -> conversationMapper.toDto(conversation))
                .toList();
    }

    // =========================================================================
    // Delete (حذف نرم - Soft Delete)
    // =========================================================================

    /**
     * حذف نرم مکالمه (علامت‌گذاری فیلدهای deleted و deletedAt).
     *
     * @param id شناسه مکالمه
     */
    @Transactional
    public void delete(UUID id) {
        log.info("Soft deleting conversation with id: {}", id);

        Conversation conversation = getConversationEntity(id);
        conversation.setDeleted(true);
        conversation.setDeletedAt(Instant.now());

        conversationRepository.save(conversation);
        log.info("Conversation soft deleted successfully with id: {}", id);
    }

    // =========================================================================
    // Private Helper Methods (متدهای کمکی خصوصی)
    // =========================================================================

    /**
     * واکشی موجودیت مکالمه از دیتابیس یا پرتاب استثنای ConversationNotFoundException.
     *
     * @param id شناسه مکالمه
     * @return موجودیت مکالمه
     */
    private Conversation getConversationEntity(UUID id) {
        return conversationRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Conversation not found with id: {}", id);
                    return new ConversationNotFoundException(id);
                });
    }
}