package com.mftplus.communication.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "ticket_histories")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder

public class TicketHistory extends BaseEntity{


    // شناسه کاربری که عملیات را انجام داده
    @Column(nullable = false)
    private UUID actorUserId;

    // نوع عملیات انجام شده
    @Column(nullable = false, length = 100)
    private String action;

    // توضیحات رویداد
    @Column(length = 255)
    private String description;

    // تاریخ و زمان وقوع رویداد
    @Column(nullable = false)
    @Builder.Default
    private Instant occurredAt = Instant.now();


    // تیکت مربوطه
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ticket_id", nullable = false)
    private Ticket ticket;
}
