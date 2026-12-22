package com.mftplus.communication.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "ticket_replies")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder

public class TicketReply extends BaseEntity{


    // شناسه کاربر فرستنده پاسخ
    @Column(nullable = false)
    private UUID senderUSerId;

    // متن پاسخ
    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    //تاریخ و زمان ارسال پاسخ
    @Column(nullable = false)
    @Builder.Default
    private Instant repliedAt = Instant.now();


    // تیکت مربوطه
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ticked_id", nullable = false)
    private Ticket ticket;

}
