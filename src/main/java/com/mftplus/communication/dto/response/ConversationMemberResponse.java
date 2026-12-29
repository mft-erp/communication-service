package com.mftplus.communication.dto.response;

import com.mftplus.communication.dto.request.ConversationMemberRequest;
import com.mftplus.communication.model.ConversationMember;

import java.time.Instant;
import java.util.UUID;

/**
 * پاسخ API برای اطلاعات عضویت در گفتگو.
 *
 * <p>نمای فقط‌خواندنی {@link ConversationMember} است که اطلاعات عضویت
 * یک کاربر و زمان اضافه شدن او به یک مکالمه را برمی‌گرداند.
 *
 * @param id شناسه یکتای رکورد عضویت
 * @param conversationId شناسه گفتگوی مربوطه
 * @param userId شناسه کاربر عضو
 * @param joinedAt زمان پیوستن کاربر به گفتگو
 *
 * @author communication-team
 * @since 1.0.0
 * @see ConversationMemberRequest
 * @see ConversationMember
 */
public record ConversationMemberResponse(
        UUID id,
        UUID conversationId,
        UUID userId,
        Instant joinedAt
) {
}