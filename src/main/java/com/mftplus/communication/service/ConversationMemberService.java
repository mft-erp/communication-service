package com.mftplus.communication.service;

import com.mftplus.communication.exception.ConversationMemberNotFoundException;
import com.mftplus.communication.model.ConversationMember;
import com.mftplus.communication.repository.ConversationMemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ConversationMemberService {

    // ریپازیتوری مربوط به اعضای گفت‌وگو
    private final ConversationMemberRepository conversationMemberRepository;

    // سازنده برای تزریق ریپازیتوری
    public ConversationMemberService(ConversationMemberRepository conversationMemberRepository) {
        this.conversationMemberRepository = conversationMemberRepository;
    }

    // ذخیره عضویت در گفت‌وگو
    public ConversationMember save(ConversationMember conversationMember) {
        return conversationMemberRepository.save(conversationMember);
    }

    // دریافت همه عضویت‌های ثبت‌شده
    public List<ConversationMember> findAll() {
        return conversationMemberRepository.findAll();
    }

    // دریافت یک عضویت با شناسه؛ در صورت نبودن، خطا اختصاصی داده می‌شود
    public ConversationMember findById(UUID id) {
        return conversationMemberRepository.findById(id)
                .orElseThrow(() -> new ConversationMemberNotFoundException(id));
    }

    // بررسی عضویت کاربر در گفت‌وگوی مشخص
    public boolean existsConversation_IdAndUserId(UUID conversationId, UUID userId) {
        return conversationMemberRepository
                .existsConversation_IdAndUserId(conversationId, userId);
    }

    // دریافت اعضای یک گفت‌وگوی مشخص
    public List<ConversationMember> findByConversation_Id(UUID conversationId) {
        return conversationMemberRepository.findByConversation_Id(conversationId);
    }

    // دریافت عضویت‌های ثبت‌شده برای یک کاربر مشخص
    public List<ConversationMember> findByUserId(UUID userId) {
        return conversationMemberRepository.findByUserId(userId);
    }

    // حذف عضویت بر اساس شناسه
    public void deleteById(UUID id) {
        if (!conversationMemberRepository.existsById(id)) {
            throw new ConversationMemberNotFoundException(id);
        }

        conversationMemberRepository.deleteById(id);
    }
}



