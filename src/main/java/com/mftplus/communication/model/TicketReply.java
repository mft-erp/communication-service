package com.mftplus.communication.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.UUID;

/**
 * موجودیت پاسخ تیکت در سامانه ارتباطات.
 *
 * <p>شناسه ارسال‌کننده، محتوای پاسخ و زمان ارسال پاسخ
 * به تیکت را نگهداری می‌کند.</p>
 *
 * <p>هر پاسخ متعلق به یک تیکت است.</p>
 *
 */
@Entity
@Table(name = "ticket_replies")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class TicketReply extends BaseEntity {

    /**
     * شناسه کاربر ارسال‌کننده پاسخ.
     */
    @Column(name = "sender_user_id")
    private UUID senderUserId;

    /**
     * محتوای پاسخ تیکت.
     */
    @Column(name = "content")
    private String content;

    /**
     * زمان ارسال پاسخ.
     */
    @Column(name = "replied_at")
    private Instant repliedAt;

    /**
     * تیکتی که این پاسخ برای آن ثبت شده است.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_id")
    private Ticket ticket;
}
