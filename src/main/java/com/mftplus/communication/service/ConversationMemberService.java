package com.mftplus.communication.service;

import com.mftplus.communication.dto.request.ConversationMemberRequest;
import com.mftplus.communication.dto.response.ConversationMemberResponse;
import com.mftplus.communication.dto.PageResponse;
import com.mftplus.communication.exception.ConversationMemberNotFoundException;
import com.mftplus.communication.exception.ConversationNotFoundException;
import com.mftplus.communication.mapper.ConversationMemberMapper;
import com.mftplus.communication.model.Conversation;
import com.mftplus.communication.model.ConversationMember;
import com.mftplus.communication.repository.ConversationMemberRepository;
import com.mftplus.communication.repository.ConversationRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت اعضای گفتگوها (ConversationMember).
 *
 * <p>این سرویس عملیات افزودن عضو، خروج/حذف نرم عضو، بررسی عضویت
 * و واکشی اعضای مکالمه را مدیریت می‌کند.</p>
 */
@Service
@Slf4j
public class ConversationMemberService {

    private final ConversationMemberRepository conversationMemberRepository;
    private final ConversationRepository conversationRepository;
    private final ConversationMemberMapper conversationMemberMapper;

    /**
     * تزریق وابستگی‌ها از طریق سازنده (Constructor Injection).
     */
    public ConversationMemberService(ConversationMemberRepository conversationMemberRepository,
                                     ConversationRepository conversationRepository,
                                     ConversationMemberMapper conversationMemberMapper) {
        this.conversationMemberRepository = conversationMemberRepository;
        this.conversationRepository = conversationRepository;
        this.conversationMemberMapper = conversationMemberMapper;
    }

    // =========================================================================
    // Create / Add Member (افزودن عضو جدید به مکالمه)
    // =========================================================================

    /**
     * افزودن یک عضو جدید به گفتگو.
     *
     * @param request اطلاعات شناسه گفتگو و شناسه کاربر
     * @return اطلاعات عضو اضافه‌شده
     */
    @Transactional
    public ConversationMemberResponse addMember(ConversationMemberRequest request) {
        log.info("Adding user: {} to conversation: {}", request.userId(), request.conversationId());

        // بررسی موجود بودن مکالمه
        Conversation conversation = getConversationEntity(request.conversationId());

        // بررسی عضویت تکراری
        boolean alreadyMember = conversationMemberRepository.existsByConversation_IdAndUserId(
                request.conversationId(),
                request.userId()
        );
        if (alreadyMember) {
            log.warn("User {} is already a member of conversation {}", request.userId(), request.conversationId());
            throw new IllegalStateException("User is already a member of this conversation.");
        }

        ConversationMember member = conversationMemberMapper.toEntity(request);
        member.setConversation(conversation);
        member.setJoinedAt(LocalDateTime.now());

        ConversationMember savedMember = conversationMemberRepository.save(member);
        log.info("User {} added successfully to conversation {} with membership id: {}",
                request.userId(), request.conversationId(), savedMember.getId());

        return conversationMemberMapper.toDto(savedMember);
    }

    // =========================================================================
    // Read (کوئری‌ها و جستجوها)
    // =========================================================================
     /**
     * واکشی اطلاعات عضویت بر اساس شناسه رکورد عضویت.
     *
     * @param id شناسه عضویت
     * @return پاسخ حاوی مشخصات عضو
     */
    @Transactional(readOnly = true)
    public ConversationMemberResponse findById(UUID id) {
        log.debug("Fetching conversation member with id: {}", id);
        ConversationMember member = getMemberEntity(id);
        return conversationMemberMapper.toDto(member);
    }

    /**
     * دریافت تمام اعضای سیستم به صورت صفحه‌بندی‌شده.
     *
     * @param pageable اطلاعات صفحه‌بندی
     * @return لیست اعضا به صورت صفحه‌بندی
     */
    @Transactional(readOnly = true)
    public PageResponse<ConversationMemberResponse> findAll(Pageable pageable) {
        log.debug("Fetching all conversation members with pagination: {}", pageable);
        Page<ConversationMemberResponse> page = conversationMemberRepository.findAll(pageable)
                .map(member -> conversationMemberMapper.toDto(member));
        return PageResponse.from(page);
    }

    /**
     * دریافت لیست تمام اعضای یک گفتگوی خاص.
     *
     * @param conversationId شناسه گفتگو
     * @return لیست اعضای گفتگو
     */
    @Transactional(readOnly = true)
    public List<ConversationMemberResponse> findByConversationId(UUID conversationId) {
        log.debug("Fetching members for conversation id: {}", conversationId);
        return conversationMemberRepository.findByConversation_Id(conversationId).stream()
                .map(member -> conversationMemberMapper.toDto(member))
                .toList();
    }

    /**
     * دریافت تمام مکالماتی که یک کاربر در آن‌ها عضویت دارد.
     *
     * @param userId شناسه کاربر
     * @return لیست رکوردهای عضویت کاربر
     */
    @Transactional(readOnly = true)
    public List<ConversationMemberResponse> findByUserId(UUID userId) {
        log.debug("Fetching memberships for user id: {}", userId);
        return conversationMemberRepository.findByUserId(userId).stream()
                .map(member -> conversationMemberMapper.toDto(member))
                .toList();
    }

    /**
     * بررسی اینکه آیا کاربری در یک گفتگوی خاص عضویت دارد یا خیر.
     *
     * @param conversationId شناسه گفتگو
     * @param userId شناسه کاربر
     * @return آیا عضو است یا خیر
     */
    @Transactional(readOnly = true)
    public boolean isMember(UUID conversationId, UUID userId) {
        return conversationMemberRepository.existsByConversation_IdAndUserId(conversationId, userId);
    }

    // =========================================================================
    // Delete (حذف نرم / خروج عضو از گفتگو)
    // =========================================================================

    /**
     * حذف نرم رکورد عضویت بر اساس شناسه عضویت.
     *
     * @param id شناسه رکورد عضویت
     */
    @Transactional
    public void delete(UUID id) {
        log.info("Soft deleting conversation member with id: {}", id);

        ConversationMember member = getMemberEntity(id);
        member.setDeleted(true);
        member.setDeletedAt(Instant.now());

        conversationMemberRepository.save(member);
        log.info("Conversation member soft deleted successfully with id: {}", id);
    }

    /**
     * خروج کاربر از یک گفتگوی مشخص با استفاده از شناسه گفتگو و شناسه کاربر.
     *
     * @param conversationId شناسه گفتگو
     * @param userId شناسه کاربر
     */
    @Transactional
    public void removeMemberByConversationAndUser(UUID conversationId, UUID userId) {
        log.info("Removing user {} from conversation {}", userId, conversationId);

        ConversationMember member = conversationMemberRepository
                .findByConversation_IdAndUserId(conversationId, userId)
                .orElseThrow(() -> {
                    log.warn("Member not found for user {} in conversation {}", userId, conversationId);
                    return new ConversationMemberNotFoundException(
                            "User " + userId + " is not a member of conversation " + conversationId);
                });

        member.setDeleted(true);
        member.setDeletedAt(Instant.now());
        conversationMemberRepository.save(member);
        log.info("User {} removed from conversation {} successfully", userId, conversationId);
    }

    // =========================================================================
    // Private Helper Methods (متدهای کمکی)
    // =========================================================================

    private ConversationMember getMemberEntity(UUID id) {
        return conversationMemberRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Conversation member not found with id: {}", id);
                    return new ConversationMemberNotFoundException(id);
                });
    }

    private Conversation getConversationEntity(UUID conversationId) {
        return conversationRepository.findById(conversationId)
                .orElseThrow(() -> {
                    log.warn("Conversation not found with id: {}", conversationId);
                    return new ConversationNotFoundException(conversationId);
                });
    }
}