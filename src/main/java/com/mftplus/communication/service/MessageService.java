package com.mftplus.communication.service;

import com.mftplus.communication.dto.request.MessageRequest;
import com.mftplus.communication.dto.response.MessageResponse;
import com.mftplus.communication.dto.PageResponse;
import com.mftplus.communication.exception.ConversationNotFoundException;
import com.mftplus.communication.mapper.MessageMapper;
import com.mftplus.communication.model.Conversation;
import com.mftplus.communication.model.Message;
import com.mftplus.communication.repository.ConversationRepository;
import com.mftplus.communication.repository.MessageRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * سرویس مربوط به مدیریت پیام‌ها (Message).
 *
 * <p>این سرویس وظیفه ارسال، دریافت تاریخچه، ویرایش و حذف پیام‌ها را بر عهده دارد.</p>
 *
 * @author communication-team
 * @since 1.0.0
 */
@Service
@Transactional
public class MessageService {

    // region زیرساخت

    private final MessageRepository messageRepository;
    private final ConversationRepository conversationRepository;
    private final MessageMapper messageMapper;

    public MessageService(
            MessageRepository messageRepository,
            ConversationRepository conversationRepository,
            MessageMapper messageMapper
    ) {
        this.messageRepository = messageRepository;
        this.conversationRepository = conversationRepository;
        this.messageMapper = messageMapper;
    }

    // endregion

    // region عملیات CRUD و ارسال پیام

    /**
     * ارسال پیام جدید در یک مکالمه.
     *
     * @param request اطلاعات پیام ارسالی
     * @return پیام ثبت‌شده در سیستم
     */
    public MessageResponse create(MessageRequest request) {
        Conversation conversation = getConversation(request.conversationId());

        Message message = messageMapper.toEntity(request);
        message.setConversation(conversation);
        message.setSentAt(LocalDateTime.now());

        return messageMapper.toDto(
                messageRepository.saveAndFlush(message)
        );
    }

    /**
     * دریافت پیام بر اساس شناسه.
     *
     * @param id شناسه پیام
     * @return اطلاعات پیام
     */
    @Transactional(readOnly = true)
    public MessageResponse findById(UUID id) {
        return messageMapper.toDto(getMessage(id));
    }

    /**
     * ویرایش متن پیام.
     *
     * @param id شناسه پیام
     * @param newContent متن جدید
     * @return پیام ویرایش‌شده
     */
    public MessageResponse updateContent(UUID id, String newContent) {
        Message message = getMessage(id);
        message.setContent(newContent);
        message.setEditedAt(LocalDateTime.now());

        return messageMapper.toDto(
                messageRepository.saveAndFlush(message)
        );
    }

    /**
     * حذف نرم (Soft Delete) پیام.
     *
     * @param id شناسه پیام
     */
    public void delete(UUID id) {
        Message message = getMessage(id);
        message.setDeleted(true);
        message.setDeletedAt(Instant.now());
    }

    // endregion

    // region تاریخچه گفتگو و پیش‌نمایش

    /**
     * دریافت تاریخچه پیام‌های یک مکالمه به‌صورت مرتب‌شده و صفحه‌بندی‌شده.
     *
     * @param conversationId شناسه گفتگو
     * @param page شماره صفحه (از 0 شروع می‌شود)
     * @param size تعداد پیام در هر صفحه
     * @return لیست صفحه‌بندی‌شده پیام‌ها
     */
    @Transactional(readOnly = true)
    public PageResponse<MessageResponse> getMessagesByConversation(UUID conversationId, int page, int size) {
        getConversation(conversationId);

        List<Message> allMessages = messageRepository.findAllByConversation_IdOrderBySentAtAsc(conversationId);
    // اعمال دستی صفحه‌بندی روی لیست پیام‌های مرتب‌شده
        int start = Math.min(page * size, allMessages.size());
        int end = Math.min(start + size, allMessages.size());
        List<Message> pagedList = (start <= end) ? allMessages.subList(start, end) : Collections.emptyList();

        Pageable pageable = PageRequest.of(page, size);
        Page<Message> messagePage = new PageImpl<>(pagedList, pageable, allMessages.size());

        return PageResponse.from(
                messagePage.map(messageMapper::toDto)
        );
    }

    /**
     * دریافت آخرین پیام یک گفتگو (جهت نمایش در لیست گفتگوها).
     *
     * @param conversationId شناسه گفتگو
     * @return آخرین پیام یا null در صورت نبود پیام
     */
    @Transactional(readOnly = true)
    public MessageResponse getLastMessage(UUID conversationId) {
        return messageRepository.findFirstByConversation_IdOrderBySentAtDesc(conversationId)
                .map(messageMapper::toDto)
                .orElse(null);
    }

    // endregion

    // region متدهای کمکی خصوصی

    private Conversation getConversation(UUID id) {
        return conversationRepository.findById(id)
                .orElseThrow(() -> new ConversationNotFoundException(id));
    }

    private Message getMessage(UUID id) {
        return messageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found with id: " + id));
    }

    // endregion
}