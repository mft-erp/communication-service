package com.mftplus.communication.dto;

import org.springframework.data.domain.Page;
import java.util.List;

/**
 * مدل استاندارد پاسخ صفحه‌بندی (Pagination) در ماژول Communication.
 *
 * <p>این رکورد اطلاعات صفحه‌بندی شیء {@link Page} اسپرینگ دیتا را به یک ساختار
 * ثابت و مستقل برای کلاینت تبدیل می‌کند تا تغییرات داخلی فریم‌ورک باعث تغییر قرارداد پاسخ نشود.
 *
 * @param <T> نوع داده آیتم‌های داخل صفحه
 * @param content فهرست رکوردهای بازگردانده‌شده در این صفحه
 * @param page ایندکس صفحه جاری (مبتنی بر صفر)
 * @param size ظرفیت یا تعداد رکوردهای درخواستی در هر صفحه
 * @param totalElements تعداد کل داده‌های موجود در دیتابیس
 * @param totalPages تعداد کل صفحات محاسبه‌شده
 * @param first آیا این صفحه، صفحه آغازین است؟
 * @param last آیا این صفحه، صفحه پایانی است؟
 */
public record PageResponse<T>(
        List<T> content,
        int page,
        int size,
        long totalElements,
        int totalPages,
        boolean first,
        boolean last
) {

    /**
     * متد فکتوری برای ایجاد یک نمونه استاندارد از روی خروجی {@link Page} اسپرینگ.
     *
     * @param page شیء صفحه‌بندی بازگشتی از ریپازیتوری
     * @param <T> نوع مدل داده
     * @return نمونه کپسوله‌شده {@link PageResponse}
     */
    public static <T> PageResponse<T> from(Page<T> page) {
        return new PageResponse<>(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast()
        );
    }
}