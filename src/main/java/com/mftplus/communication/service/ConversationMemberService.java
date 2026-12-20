package com.mftplus.communication.service;

import com.mftplus.communication.exception.ConversationMemberNotFoundException;
import com.mftplus.communication.model.ConversationMember;
import com.mftplus.communication.repository.ConversationMemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class ConversationMemberService {

    // ==================== وابستگی‌ها ====================

    private final ConversationMemberRepository conversationMemberRepository;

    // ==================== سازنده صریح ====================

    public ConversationMemberService(ConversationMemberRepository conversationMemberRepository) {
        this.conversationMemberRepository = conversationMemberRepository;
    }

    // ==================== متدهای ثبت و تغییر داده (Write) ====================

    /**
     * افزودن کاربر به مکالمه
     */
    @Transactional
    public ConversationMember save(ConversationMember conversationMember) {
        return conversationMemberRepository.save(conversationMember);
    }

    /**
     * حذف عضو مکالمه با بررسی وجود
     */
    @Transactional
    public void deleteById(UUID id) {
        if (!conversationMemberRepository.existsById(id)) {
            throw new ConversationMemberNotFoundException(id);
        }
        conversationMemberRepository.deleteById(id);
    }

    // ==================== متدهای واکشی و جست‌وجو (Read) ====================

    /**
     * دریافت همه اعضا
     */
    public List<ConversationMember> findAll() {
        return conversationMemberRepository.findAll();
    }

    /**
     * دریافت یک عضو با شناسه
     */
    public ConversationMember findById(UUID id) {
        return conversationMemberRepository.findById(id)
                .orElseThrow(() -> new ConversationMemberNotFoundException(id));
    }

    /**
     * بررسی وجود عضویت کاربر در مکالمه
     */
    public boolean existsConversation_IdAndUserId(UUID conversationId, UUID userId) {
        return conversationMemberRepository.existsConversation_IdAndUserId(conversationId, userId);
    }

    /**
     * دریافت اعضای یک مکالمه
     */
    public List<ConversationMember> findByConversation_Id(UUID conversationId) {
        return conversationMemberRepository.findByConversation_Id(conversationId);
    }

    /**
     * دریافت مکالمه‌های یک کاربر
     */
    public List<ConversationMember> findByUserId(UUID userId) {
        return conversationMemberRepository.findByUserId(userId);
    }
}