package com.mftplus.communication.repository;

import com.mftplus.communication.enums.ConversationType;
import com.mftplus.communication.model.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Repository مربوط به موجودیت مکالمه (Conversation).
 *
 * <p>این اینترفیس عملیات دسترسی به داده‌ها برای جدول conversations را مدیریت می‌کند
 * و امکان جستجوی مکالمات بر اساس سازنده، نوع مکالمه و عنوان را فراهم می‌سازد.</p>
 */
@Repository
public interface ConversationRepository extends JpaRepository<Conversation, UUID> {

    /**
     * دریافت لیست تمام گفتگوهایی که توسط یک کاربر خاص ایجاد شده‌اند.
     *
     * @param createdByUserId شناسه کاربری ایجادکننده مکالمه
     * @return لیستی از مکالمات ایجادشده توسط کاربر
     */
    List<Conversation> findByCreatedByUserId(UUID createdByUserId);

    /**
     * دریافت گفتگوها بر اساس نوع آن‌ها (خصوصی DIRECT یا گروهی GROUP).
     *
     * @param type نوع مکالمه
     * @return لیستی از مکالمات با نوع مشخص‌شده
     */
    List<Conversation> findByType(ConversationType type);

    /**
     * جستجوی گفتگوها بر اساس بخشی از عنوان بدون حساسیت به حروف کوچک و بزرگ.
     * کلمه Containing معادل LIKE %title% در SQL است و IgnoreCase حساسیت به بزرگی و کوچکی حروف را برمی‌دارد.
     *
     * @param title متن جستجو در عنوان
     * @return لیستی از مکالماتی که عنوان آن‌ها شامل متن ورودی است
     */
    List<Conversation> findByTitleContainingIgnoreCase(String title);
}