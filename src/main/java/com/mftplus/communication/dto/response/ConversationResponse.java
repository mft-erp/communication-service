package com.mftplus.communication.dto.response;

import com.mftplus.communication.dto.request.ConversationRequest;
import com.mftplus.communication.enums.ConversationType;
import com.mftplus.communication.model.Conversation;

import java.util.UUID;

/**
 * پاسخ API برای اطلاعات یک گفتگو.
 *
 * <p>نمای فقط‌خواندنی {@link Conversation} است که مشخصات کلی
 * اتاق گفتگو یا چت را به کلاینت ارائه می‌دهد.
 *
 * @param id شناسه یکتای گفتگو
 * @param title عنوان گفتگو
 * @param type نوع گفتگو (تک‌به‌تک یا گروهی)
 *
 * @author communication-team
 * @since 1.0.0
 * @see ConversationRequest
 * @see Conversation
 */
public record ConversationResponse(
        UUID id,
        String title,
        ConversationType type
) {
}