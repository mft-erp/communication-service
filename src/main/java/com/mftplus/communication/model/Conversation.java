package com.mftplus.communication.model;

import com.mftplus.communication.enums.ConversationType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "conversations")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Conversation extends BaseEntity {

    //======= فیلدهای داخلی ======

    //عنوان گفتگو
    @Column(length = 255)
    private String title;

    //نوع گفتگو
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 25)
    private ConversationType type;

    //شناسه کاریری که گفتگو را ایجاد کرده است
    @Column(nullable = false)
    private UUID createdByUserId;

    //====== فیلد های ارجاعی =======

    //لیست اعضای عضو این گفتگو
    @OneToMany(mappedBy = "conversation", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ConversationMember> members = new ArrayList<>();

    //لیست پیام های رد و بدل شده در این گفتگو
    @OneToMany(mappedBy = "coversation", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Messege> messege = new ArrayList<>();




}
