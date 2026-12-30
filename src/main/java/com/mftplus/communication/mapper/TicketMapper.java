package com.mftplus.communication.mapper;

import com.mftplus.communication.dto.request.TicketRequest;
import com.mftplus.communication.dto.response.TicketResponse;
import com.mftplus.communication.model.Ticket;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

/**
 * نگاشت بین موجودیت {@link Ticket} و DTOهای مربوط به آن.
 */
@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface TicketMapper extends BaseMapper<
        Ticket,
        TicketRequest,
        TicketResponse> {

    // region DTO to Entity (تبدیل ورودی کاربر به انتیتی دیتابیس)

    @Override
    @BeanMapping(ignoreUnmappedSourceProperties = "categoryId")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "subject", source = "title") // تبدیل عنوان به موضوع در انتیتی
    @Mapping(target = "ticketNumber", ignore = true) // شماره تیکت در سرویس تولید می‌شود
    @Mapping(target = "assignedToUserId", ignore = true) // در ابتدای ثبت تیکت هنوز کارشناسی تخصیص نیافته
    @Mapping(target = "status", ignore = true) // وضعیت اولیه در سرویس OPEN می‌شود
    @Mapping(target = "category", ignore = true) // دسته‌بندی در سرویس پیدا و ست می‌شود
    @Mapping(target = "closedAt", ignore = true)
    @Mapping(target = "replies", ignore = true)
    @Mapping(target = "histories", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    Ticket toEntity(TicketRequest request);

    // endregion

    // region Entity to DTO (تبدیل موجودیت دیتابیس به خروجی برای کاربر)

    @Override
    @BeanMapping(ignoreUnmappedSourceProperties = {
            "createdBy",
            "lastModifiedAt",
            "lastModifiedBy",
            "deletedAt",
            "deleted",
            "version",
            "replies",
            "histories"
    })
    @Mapping(target = "title", source = "subject") // موضوع انتیتی را در خروجی به عنوان title برمی‌گرداند
    @Mapping(target = "assignedUserId", source = "assignedToUserId") // شناسه کارشناس را با نام درست به ریسپانس می‌دهد
    @Mapping(target = "categoryId", source = "category.id") // استخراج آی‌دی دسته‌بندی از دل آبجکت
    TicketResponse toDto(Ticket entity);

    // endregion

    // region Lists

    @Override
    List<Ticket> toEntityList(List<TicketRequest> requestList);

    @Override
    List<TicketResponse> toResponseList(List<Ticket> entityList);

    // endregion
}