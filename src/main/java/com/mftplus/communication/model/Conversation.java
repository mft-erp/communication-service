package com.mftplus.communication.model;

import com.mftplus.communication.enums.ConversationType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * موجودیت مکالمه در سامانه ارتباطات.
 *
 * <p>این موجودیت اطلاعات اصلی یک مکالمه، شامل عنوان، نوع مکالمه
 * و شناسه کاربری ایجادکننده آن را نگهداری می‌کند.</p>
 *
 * <p>هر مکالمه می‌تواند شامل چند عضو و چند پیام باشد.</p>
 *
 * <p>ویژگی‌های مشترک موجودیت‌ها را از BaseEntity به ارث می‌برد.</p>
 *
 */
@Entity
@Table(name = "conversations")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder

public class Conversation extends BaseEntity {

    /**
     * عنوان مکالمه.
     */
    @Column(name = "title")
    private String title;

    /**
     * نوع مکالمه؛ خصوصی یا گروهی.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private ConversationType type;

    /**
     * شناسه کاربری که مکالمه را ایجاد کرده است.
     * این شناسه یک UUID ساده است و رابطه JPA محسوب نمی‌شود.
     */
    @Column(name = "created_by_user_id", nullable = false)
    private UUID createdByUserId;

    /**
     * اعضای این مکالمه.
     * رابطه در سمت ConversationMember با فیلد conversation مدیریت می‌شود.
     */
    @OneToMany(mappedBy = "conversation", fetch = FetchType.LAZY)
    @Builder.Default
    private List<ConversationMember> members = new ArrayList<>();

    /**
     * پیام‌های ثبت‌شده در این مکالمه.
     * رابطه در سمت Message با فیلد conversation مدیریت می‌شود.
     */
    @OneToMany(mappedBy = "conversation", fetch = FetchType.LAZY)
    @Builder.Default
    private List<Message> messages = new ArrayList<>();
}
