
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
 * موجودیت پیام در سامانه ارتباطات.
 *
 * <p>اطلاعات پیام شامل شناسه ارسال‌کننده، محتوای پیام،
 * زمان ارسال و زمان ویرایش را نگهداری می‌کند.</p>
 *
 * <p>هر پیام متعلق به یک مکالمه است.</p>
 *
 */
@Entity
@Table(name = "messages")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Message extends BaseEntity {

    /**
     * شناسه کاربر ارسال‌کننده پیام.
     */
    @Column(name = "sender_user_id")
    private UUID senderUserId;

    /**
     * محتوای پیام.
     */
    @Column(name = "content")
    private String content;

    /**
     * زمان ارسال پیام.
     */
    @Column(name = "sent_at")
    private LocalDateTime sentAt;

    /**
     * زمان ویرایش پیام.
     */
    @Column(name = "edited_at")
    private LocalDateTime editedAt;

    /**
     * مکالمه‌ای که پیام در آن ارسال شده است.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conversation_id")
    private Conversation conversation;
}
