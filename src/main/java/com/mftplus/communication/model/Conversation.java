package com.mftplus.communication.model;

import com.mftplus.communication.enums.ConversationType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * موجودیت گفتگو در سرویس Communication.
 *
 * هر گفتگو می‌تواند دارای چند عضو و چند پیام باشد.
 * اطلاعات مربوط به کاربران در سرویس Identity نگهداری می‌شود؛
 * بنابراین شناسه کاربران در این سرویس فقط به‌صورت UUID ذخیره می‌شود.
 */
@Entity
@Table(name = "conversations")

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class Conversation extends BaseEntity {

    /**
     * عنوان گفتگو
     */
    @Column(name = "title")
    private String title;

    /**
     * نوع گفتگو:
     * DIRECT برای گفتگوی خصوصی
     * GROUP برای گفتگوی گروهی
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private ConversationType type;

    /**
     * شناسه کاربری که گفتگو را ایجاد کرده است.
     * متعلق به سرویس Identity است.
     */
    @Column(name = "created_by_user_id", nullable = false)
    private UUID createdByUserId;

    /**
     * اعضای گفتگو.
     *
     * mappedBy نشان می‌دهد مالک رابطه در Entity
     * مربوط به ConversationMember قرار دارد.
     */
    @OneToMany(
            mappedBy = "conversation",
            fetch = FetchType.LAZY
    )
    @Builder.Default
    private List<ConversationMember> members = new ArrayList<>();

    /**
     * پیام‌های متعلق به گفتگو.
     *
     * مالک رابطه در Entity مربوط به Message است.
     */
    @OneToMany(
            mappedBy = "conversation",
            fetch = FetchType.LAZY
    )
    @Builder.Default
    @ToString.Exclude
    private List<Message> messages = new ArrayList<>();
}
