package com.mftplus.communication.model;

import com.mftplus.communication.enums.TicketPriority;
import com.mftplus.communication.enums.TicketStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tickets")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder

public class Ticket extends BaseEntity{


    // شماره ی تیکت
    @Column(nullable = false, unique = true, length = 100)
    private String ticketNumber;

    // موضوع تیکت
    @Column(nullable = false, length = 200)
    private String subject;

    // متن توضیحات تیکت
    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    //شناسه کاربر ثبت کننده تیکت
    @Column(nullable = false)
    private UUID requesterUserId;

    // شناسه کاربر ارجاع شده (پشتیبان)
    @Column
    private UUID assignedToUserId;

    //شناسه دپارتمان مربوطه
    @Column
    private UUID departmentId;

    // وضعیت تیکت
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 25)
    private TicketStatus status;

    //اولویت تیکت
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 25)
    private TicketPriority priority;

    // تاریخ و زمان بسته شدن تیکت
    @Column
    private Instant closedAt;


    // دسته بندی تیکت
    @OneToMany(mappedBy = "ticket", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<TicketReply> replis = new ArrayList<>();

    // تاریخچه تغییرات تیکت
    @OneToMany(mappedBy = "ticket", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<TicketHistory> histories = new ArrayList<>();
    }

