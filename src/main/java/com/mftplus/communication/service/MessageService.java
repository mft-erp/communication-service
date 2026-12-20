package com.mftplus.communication.service;

import com.mftplus.communication.exception.MessageNotFoundException;
import com.mftplus.communication.model.Message;
import com.mftplus.communication.repository.MessageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class MessageService {

    // ==================== وابستگی‌ها ====================

    private final MessageRepository messageRepository;

    // ==================== سازنده صریح ====================

    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    // ==================== متدهای ثبت و تغییر داده (Write) ====================

    /**
     * ارسال و ذخیره پیام
     */
    @Transactional
    public Message save(Message message) {
        return messageRepository.save(message);
    }

    /**
     * حذف پیام با بررسی وجود
     */
    @Transactional
    public void deleteById(UUID id) {
        if (!messageRepository.existsById(id)) {
            throw new MessageNotFoundException(id);
        }
        messageRepository.deleteById(id);
    }

    // ==================== متدهای واکشی و جست‌وجو (Read) ====================

    /**
     * دریافت همه پیام‌ها
     */
    public List<Message> findAll() {
        return messageRepository.findAll();
    }

    /**
     * دریافت پیام با شناسه
     */
    public Message findById(UUID id) {
        return messageRepository.findById(id)
                .orElseThrow(() -> new MessageNotFoundException(id));
    }

    /**
     * دریافت پیام‌های یک مکالمه خاص
     */
    public List<Message> findAllByConversation_Id(UUID conversationId) {
        return messageRepository.findAllByConversation_Id(conversationId);
    }

    /**
     * دریافت پیام‌های ارسال‌شده توسط یک کاربر
     */
    public List<Message> findBySenderUserId(UUID senderUserId) {
        return messageRepository.findBySenderUserId(senderUserId);
    }
}