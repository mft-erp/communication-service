package com.mftplus.communication.service;

import com.mftplus.communication.enums.ConversationType;
import com.mftplus.communication.exception.ConversationNotFoundException;
import com.mftplus.communication.model.Conversation;
import com.mftplus.communication.repository.ConversationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class ConversationService {

    // ==================== وابستگی‌ها ====================

    private final ConversationRepository conversationRepository;

    // ==================== سازنده صریح ====================

    public ConversationService(ConversationRepository conversationRepository) {
        this.conversationRepository = conversationRepository;
    }

    // ==================== متدهای ثبت و تغییر داده (Write) ====================

    /**
     * ذخیره‌سازی یک مکالمه جدید
     */
    @Transactional
    public Conversation save(Conversation conversation) {
        return conversationRepository.save(conversation);
    }

    /**
     * حذف یک مکالمه با بررسی وجود قبلی آن
     */
    @Transactional
    public void deleteById(UUID id) {
        if (!conversationRepository.existsById(id)) {
            throw new ConversationNotFoundException(id);
        }
        conversationRepository.deleteById(id);
    }

    // ==================== متدهای واکشی و جست‌وجو (Read) ====================

    /**
     * دریافت تمام مکالمه‌ها
     */
    public List<Conversation> findAll() {
        return conversationRepository.findAll();
    }

    /**
     * دریافت مکالمه با شناسه
     */
    public Conversation findById(UUID id) {
        return conversationRepository.findById(id)
                .orElseThrow(() -> new ConversationNotFoundException(id));
    }

    /**
     * دریافت مکالمه‌های ایجادشده توسط یک کاربر
     */
    public List<Conversation> findByCreatedByUserId(UUID createdByUserId) {
        return conversationRepository.findByCreatedByUserId(createdByUserId);
    }

    /**
     * دریافت مکالمه‌ها بر اساس نوع مکالمه
     */
    public List<Conversation> findByType(ConversationType type) {
        return conversationRepository.findByType(type);
    }

    /**
     * جست‌وجوی مکالمه با بخشی از عنوان
     */
    public List<Conversation> findByTitleContainingIgnoreCase(String title) {
        return conversationRepository.findByTitleContainingIgnoreCase(title);
    }
}