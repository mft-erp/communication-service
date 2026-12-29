package com.mftplus.communication.dto.request;

import com.mftplus.communication.dto.response.ConversationResponse;
import com.mftplus.communication.enums.ConversationType;
import com.mftplus.communication.model.Conversation;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Set;
import java.util.UUID;

/**
 * <p>درخواست ایجاد گفتگوی جدید (تک‌به‌تک یا گروهی).
 *
 * <p>شامل نوع گفتگو، عنوان و شناسه کاربرانی است که باید به گفتگو افزوده شوند.
 *
 * @param title عنوان گفتگو (برای چت گروهی الزامی و حداکثر ۲۵۵ کاراکتر)
 * @param type نوع گفتگو (DIRECT برای دو نفره یا GROUP برای گروهی)
 * @param memberUserIds فهرست شناسه کاربران اولیه حاضر در گفتگو
 *
 * @author communication-team
 * @since 1.0.0
 * @see ConversationResponse
 * @see Conversation
 */
public record ConversationRequest(

        @Size(max = 255, message = "Title cannot exceed 255 characters")
        @Schema(description = "Title of the conversation", example = "Project Coordination Group")
        String title,

        @NotNull(message = "Conversation type is required")
        @Schema(description = "Type of conversation", example = "GROUP")
        ConversationType type,

        @NotEmpty(message = "At least one member is required")
        @Schema(description = "User IDs of initial participants", example = "[\"3fa85f64-5717-4562-b3fc-2c963f66afa6\", \"e7b8c2a1-5d4e-4f3b-8a1c-9d0e2f1a3b4c\"]")
        Set<UUID> memberUserIds
) {
}