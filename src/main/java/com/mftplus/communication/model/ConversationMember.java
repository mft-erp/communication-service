package com.mftplus.communication.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.UUID;

/**
 * موجودیت اعضای گفتگو در سرویس Communication.
 *
 * این Entity مشخص می‌کند چه کاربرانی عضو یک گفتگو هستند
 * و هر کاربر در چه زمانی به گفتگو پیوسته است.
 *
 * اطلاعات کاربران در سرویس Identity نگهداری می‌شود.
 */
@Entity
@Table(name = "conversation_members")
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class ConversationMember extends BaseEntity {

    /**
     * شناسه کاربر عضو گفتگو.
     * این شناسه متعلق به سرویس Identity است.
     */
    @Column(name = "user_id", nullable = false)
    private UUID userId;

    /**
     * زمان پیوستن کاربر به گفتگو.
     */
    @Column(name = "joined_at", nullable = false)
    private Instant joinedAt;

    /**
     * آخرین زمان مشاهده پیام‌های گفتگو توسط کاربر.
     */
    @Column(name = "last_read_at")
    private Instant lastReadAt;

    /**
     * گفتگویی که این کاربر عضو آن است.
     *
     * مالک رابطه این سمت است و کلید خارجی
     * conversation_id در جدول conversation_members قرار می‌گیرد.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conversation_id", nullable = false)
    private Conversation conversation;
}
