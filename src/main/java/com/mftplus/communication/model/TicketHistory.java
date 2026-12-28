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
 * موجودیت تاریخچه تیکت در سامانه ارتباطات.
 *
 * <p>اطلاعات تغییرات و رویدادهای مربوط به تیکت،
 * شامل عامل تغییر، نوع عملیات، توضیحات و زمان وقوع
 * رویداد را نگهداری می‌کند.</p>
 *
 * <p>هر سابقه متعلق به یک تیکت است.</p>
 *
 */
@Entity
@Table(name = "ticket_histories")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class TicketHistory extends BaseEntity {

    /**
     * شناسه کاربری که عملیات را انجام داده است.
     */
    @Column(name = "actor_user_id")
    private UUID actorUserId;

    /**
     * نوع عملیات انجام‌شده روی تیکت.
     */
    @Column(name = "action")
    private String action;

    /**
     * توضیحات مربوط به عملیات.
     */
    @Column(name = "description")
    private String description;

    /**
     * زمان وقوع رویداد.
     */
    @Column(name = "occurred_at")
    private Instant occurredAt;

    /**
     * تیکتی که این رویداد به آن مربوط است.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_id")
    private Ticket ticket;
}
