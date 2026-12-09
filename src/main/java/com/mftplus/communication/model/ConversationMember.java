package com.mftplus.communication.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "conversation_members")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class ConversationMember extends BaseEntity {

    //======= فیلد های داخلی =======

    //شناسه کاربر در گفتگو
    @Column(nullable = false)
    private UUID userId;

    //تاریخ و زمان پیوستن کاربر به گفتگو
    @Column(nullable = false)
    @Builder.Default
    private Instant joinedAt = Instant.now();

    //تازیخ و زمان آخرین باری که کاربر گفتگو را خوانده
    @Column
    private Instant lastReadAt;

    //======= فیلد های ارجاعی =======
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "conversation_id", nullable = false)
    private Conversation conversation;
}
