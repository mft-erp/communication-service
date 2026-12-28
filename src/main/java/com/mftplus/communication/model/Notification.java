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
 * موجودیت اعلان در سامانه ارتباطات.
 *
 * <p>اطلاعات اعلان، شامل دریافت‌کننده، عنوان، محتوا،
 * سرویس مبدأ، شناسه مرجع، وضعیت خوانده شدن و زمان
 * خواندن اعلان را نگهداری می‌کند.</p>
 *
 */
@Entity
@Table(name = "notifications")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Notification extends BaseEntity {

    /**
     * شناسه کاربر دریافت‌کننده اعلان.
     */
    @Column(name = "recipient_user_id")
    private UUID recipientUserId;

    /**
     * عنوان اعلان.
     */
    @Column(name = "title")
    private String title;

    /**
     * محتوای اعلان.
     */
    @Column(name = "content")
    private String content;

    /**
     * نام سرویس مبدأ ایجاد اعلان.
     */
    @Column(name = "source_service")
    private String sourceService;

    /**
     * شناسه رکورد مرجع اعلان.
     */
    @Column(name = "reference_id")
    private UUID referenceId;

    /**
     * مشخص می‌کند اعلان خوانده شده است یا خیر.
     */
    @Column(name = "read")
    private Boolean read;

    /**
     * زمان خوانده شدن اعلان.
     */
    @Column(name = "read_at")
    private Instant readAt;
}
