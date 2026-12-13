package com.mftplus.communication.service;

import com.mftplus.communication.exception.MessageNotFoundException;
import com.mftplus.communication.model.Message;
import com.mftplus.communication.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

// سرویس مدیریت پیام‌های گفت‌وگو
@Service
public class MessageService {

    // ریپازیتوری دسترسی به داده‌های پیام
    private final MessageRepository messageRepository;

    // سازنده برای تزریق ریپازیتوری
    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    // ذخیره یا به‌روزرسانی پیام
    public Message save(Message message) {
        return messageRepository.save(message);
    }

    // دریافت همه پیام‌ها
    public List<Message> findAll() {
        return messageRepository.findAll();
    }

    // دریافت پیام با شناسه؛ در صورت نبودن، خطا اختصاصی داده می‌شود
    public Message findById(UUID id) {
        return messageRepository.findById(id)
                .orElseThrow(() -> new MessageNotFoundException(id));
    }

    // دریافت همه پیام‌های یک گفت‌وگوی مشخص
    public List<Message> findAllByConversation_Id(UUID conversationId) {
        return messageRepository.findAllByConversation_Id(conversationId);
    }

    // دریافت پیام‌های ارسال‌شده توسط یک کاربر مشخص
    public List<Message> findBySenderUserId(UUID senderUserId) {
        return messageRepository.findBySenderUserId(senderUserId);
    }

    // حذف پیام بر اساس شناسه
    public void deleteById(UUID id) {
        if (!messageRepository.existsById(id)) {
            throw new MessageNotFoundException(id);
        }

        messageRepository.deleteById(id);
    }
}