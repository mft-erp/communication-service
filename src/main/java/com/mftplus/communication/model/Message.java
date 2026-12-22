package com.mftplus.communication.model;


import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "messages")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Message extends BaseEntity {


    //متن پیام
    @Column(nullable = false, columnDefinition =  "TEXT")
    private String content;

    //زمان ارسال پیام
    @Column(nullable = false)
    @Builder.Default
    private Instant sentAt = Instant.now();

    // زمان ویرایش پیام
    @Column
    private Instant editedAt;

    //وضعیت خوانده شدن پیام
//    @Builder.Default
//    @Column(nullable = false)
//    private Boolean idsRead = false;

    // شناسه کاربر فرستنده پیام
    @Column(nullable = false)
    private UUID senderUserId;

    // گفتگویی که پیام در آن ثبت شده است
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "conversation_id", nullable = false)
    private Conversation conversation;
}

