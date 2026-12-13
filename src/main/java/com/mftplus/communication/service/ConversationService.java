package com.mftplus.communication.service;

import com.mftplus.communication.enums.ConversationType;
import com.mftplus.communication.exception.ConversationNotFoundException;
import com.mftplus.communication.model.Conversation;
import com.mftplus.communication.repository.ConversationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ConversationService {

    // ارجاع به ریپازیتوری گفت‌وگو جهت دسترسی به عملیات‌های پایگاه داده
    private final ConversationRepository conversationRepository;

    // سازنده کلاس جهت تزریق وابستگی
    public ConversationService(ConversationRepository conversationRepository) {
        this.conversationRepository = conversationRepository;
    }

    // ذخیره گفت‌وگو در سیستم
    public Conversation save(Conversation conversation) {
        return conversationRepository.save(conversation);
    }

    // دریافت لیست کل گفت‌وگوهای موجود در سیستم
    public List<Conversation> findAll() {
        return conversationRepository.findAll();
    }

    // دریافت یک گفت‌وگو بر اساس شناسه یکتا
    public Conversation findById(UUID id) {
        return conversationRepository.findById(id)
                .orElseThrow(() -> new ConversationNotFoundException(id));
    }

    // دریافت تمامی گفت‌وگوهای ایجادشده توسط یک کاربر مشخص
    public List<Conversation> findByCreatedByUserId(UUID createdByUserId) {
        return conversationRepository.findByCreatedByUserId(createdByUserId);
    }

    // دریافت تمامی گفت‌وگوها بر اساس نوع گفت‌وگو
    public List<Conversation> findByType(ConversationType type) {
        return conversationRepository.findByType(type);
    }

    // جستجوی گفت‌وگوها بر اساس عنوان بدون حساسیت به حروف کوچک و بزرگ
    public List<Conversation> findByTitleContainingIgnoreCase(String title) {
        return conversationRepository.findByTitleContainingIgnoreCase(title);
    }

    // حذف یک گفت‌وگو بر اساس شناسه با بررسی اعتبارسنجی وجود رکورد
    public void deleteById(UUID id) {
        if (!conversationRepository.existsById(id)) {
            throw new ConversationNotFoundException(id);
        }
        conversationRepository.deleteById(id);
    }
}