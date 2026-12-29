package com.mftplus.communication.repository;

import com.mftplus.communication.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository مربوط به موجودیت پیام (Message).
 *
 * <p>این اینترفیس وظیفه تعامل با جدول messages در دیتابیس را بر عهده دارد
 * و امکاناتی مانند دریافت تاریخچه چت، یافتن آخرین پیام و پیام‌های یک فرستنده را فراهم می‌کند.</p>
 */
@Repository
public interface MessageRepository extends JpaRepository<Message, UUID> {

    /**
     * دریافت تمام پیام‌های یک مکالمه به ترتیب زمان ارسال (از قدیمی‌ترین به جدیدترین).
     * عبارت OrderBySentAtAsc پیام‌ها را مرتب تحویل می‌دهد تا چت به ترتیب نمایش داده شود.
     *
     * @param conversationId شناسه مکالمه
     * @return لیست مرتب‌شده‌ی پیام‌ها (در صورت نبود پیام، لیست خالی برمی‌گردد)
     */
    List<Message> findAllByConversation_IdOrderBySentAtAsc(UUID conversationId);

    /**
     * دریافت آخرین پیام ارسال‌شده در یک مکالمه خاص.
     * برای نمایش آخرین پیام در پیش‌نمایش لیست چت‌ها استفاده می‌شود.
     * چون ممکن است مکالمه هیچ پیامی نداشته باشد، خروجی Optional است تا از خطای Null جلوگیری شود.
     *
     * @param conversationId شناسه مکالمه
     * @return یک Optional شامل آخرین پیام در صورت وجود
     */
    Optional<Message> findFirstByConversation_IdOrderBySentAtDesc(UUID conversationId);

    /**
     * دریافت پیام‌های یک مکالمه (بدون ترتیب زمانی خاص).
     */
    List<Message> findAllByConversation_Id(UUID conversationId);

    /**
     * دریافت تمام پیام‌هایی که توسط یک کاربر خاص ارسال شده‌اند.
     *
     * @param senderUserId شناسه کاربر فرستنده
     * @return لیست پیام‌های ارسال‌شده توسط آن کاربر
     */
    List<Message> findBySenderUserId(UUID senderUserId);
}