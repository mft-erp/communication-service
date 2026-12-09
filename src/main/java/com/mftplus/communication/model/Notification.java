package com.mftplus.communication.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "notifications")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder

public class Notification extends BaseEntity {


    //شناسه کاربری که اعلان را دریافت میکند
    @Column(nullable = false)
    private UUID recipientUserId;

    //عنوان اعلان
    @Column(nullable = false, length = 150)
    private String title;

    //متن اعلان
    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    //سرویس مبدا ارسال کننده اعلان
    @Column(length = 50)
    private String sourceService;

    //شناسه مرجع مرتبط با اعلان
    @Column
    private UUID referenceId;

    //وضعیت خوانده شده اعلان
    @Builder.Default
    @Column(name = "is_read", nullable = false)
    private Boolean read = false;

    //تاریخ و زمان خوانده شدن اعلان
    @Column
    private Instant readAt;

   }

