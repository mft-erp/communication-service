package com.mftplus.communication.dto.request;

import com.mftplus.communication.dto.response.ConversationMemberResponse;
import com.mftplus.communication.model.ConversationMember;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

/**
 * <p>درخواست افزودن یک عضو به گفتگوی مشخص.
 *
 * <p>شامل شناسه گفتگو و شناسه کاربری فردی است که باید به گفتگو افزوده شود.
 * زمان پیوستن ({@code joinedAt}) به طور خودکار در سمت سرور ثبت می‌شود.
 *
 * @param conversationId شناسه یکتای گفتگوی مقصد
 * @param userId شناسه کاربری که به گفتگو اضافه می‌شود
 *
 * @author communication-team
 * @since 1.0.0
 * @see ConversationMemberResponse
 * @see ConversationMember
 */
public record ConversationMemberRequest(

        @NotNull(message = "Conversation ID is required")
        @Schema(description = "ID of the target conversation", example = "9b1deb4d-3b7d-4bad-9bdd-2b0d7b3dcb6d")
        UUID conversationId,

        @NotNull(message = "User ID is required")
        @Schema(description = "User ID of the member to add", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
        UUID userId
) {
}