package com.mftplus.communication.model;

import com.mftplus.communication.enums.TicketPriority;
import com.mftplus.communication.enums.TicketStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * موجودیت تیکت در سامانه ارتباطات.
 *
 * <p>اطلاعات تیکت، شامل شماره، موضوع، توضیحات،
 * درخواست‌کننده، مسئول رسیدگی، دپارتمان، وضعیت،
 * اولویت و زمان بسته شدن را نگهداری می‌کند.</p>
 *
 * <p>هر تیکت به یک دسته‌بندی تعلق دارد و می‌تواند
 * دارای چند پاسخ و چند سابقه تغییرات باشد.</p>
 */
@Entity
@Table(name = "tickets")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Ticket extends BaseEntity {

    /**
     * شماره اختصاصی تیکت.
     */
    @Column(name = "ticket_number", length = 50)
    private String ticketNumber;

    /**
     * موضوع تیکت.
     */
    @Column(name = "subject", length = 255)
    private String subject;

    /**
     * توضیحات تیکت.
     */
    @Column(name = "description", length = 4000)
    private String description;

    /**
     * شناسه کاربر درخواست‌کننده تیکت.
     */
    @Column(name = "requester_user_id")
    private UUID requesterUserId;

    /**
     * شناسه کاربر مسئول رسیدگی به تیکت.
     */
    @Column(name = "assigned_to_user_id")
    private UUID assignedToUserId;

    /**
     * شناسه دپارتمان مرتبط با تیکت.
     */
    @Column(name = "department_id")
    private UUID departmentId;

    /**
     * وضعیت فعلی تیکت.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private TicketStatus status;

    /**
     * اولویت تیکت.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "priority")
    private TicketPriority priority;

    /**
     * زمان بسته شدن تیکت.
     */
    @Column(name = "closed_at")
    private Instant closedAt;

    /**
     * دسته‌بندی مربوط به تیکت.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private TicketCategory category;

    /**
     * پاسخ‌های ثبت‌شده برای تیکت.
     */
    @Builder.Default
    @OneToMany(mappedBy = "ticket", fetch = FetchType.LAZY)
    private List<TicketReply> replies = new ArrayList<>();

    /**
     * سوابق تغییرات تیکت.
     */
    @Builder.Default
    @OneToMany(mappedBy = "ticket", fetch = FetchType.LAZY)
    private List<TicketHistory> histories = new ArrayList<>();
}