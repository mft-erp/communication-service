package com.mftplus.communication.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * موجودیت عضو مکالمه در سامانه ارتباطات.
 *
 * <p>اطلاعات عضویت کاربر در مکالمه، شامل شناسه کاربر،
 * زمان پیوستن و آخرین زمان خواندن مکالمه را نگهداری می‌کند.</p>
 *
 * <p>هر عضو به یک مکالمه تعلق دارد.</p>
 */
@Entity
@Table(name = "conversation_members")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class ConversationMember extends BaseEntity {

    /**
     * شناسه کاربر عضو مکالمه.
     */
    @Column(name = "user_id")
    private UUID userId;

    /**
     * زمان پیوستن کاربر به مکالمه.
     */
    @Column(name = "joined_at")
    private LocalDateTime joinedAt;

    /**
     * آخرین زمان خواندن مکالمه توسط کاربر.
     */
    @Column(name = "last_read_at")
    private LocalDateTime lastReadAt;

    /**
     * مکالمه‌ای که کاربر عضو آن است.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conversation_id")
    private Conversation conversation;
}
