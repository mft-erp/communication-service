package com.mftplus.communication.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

/**
 * موجودیت دسته‌بندی تیکت‌ها (TicketCategory)
 * ارث‌بری شده از BaseEntity برای دریافت شناسه (id) و فیلدهای سیستمی
 */
@Entity
@Table(name = "ticket_category_tbl")

@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
@ToString(callSuper = true)

public class TicketCategory extends BaseEntity {

    /**
     * عنوان دسته‌بندی تیکت (مانند مالی، پشتیبانی فنی، اداری)
     */
    @NotBlank(message = "Title cannot be blank")
    @Size(min = 2, max = 100, message = "Title must be between 2 and 100 characters")
    @Column(name = "title", nullable = false, length = 100, unique = true)
    private String title;

    /**
     * توضیحات تکمیلی دسته‌بندی
     */
    @Size(max = 500, message = "Description cannot exceed 500 characters")
    @Column(name = "description", length = 500)
    private String description;
}