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
 *
 * <p>این اینترفیس مسئولیت تبدیل درخواست‌های ایجاد تیکت پشتیبانی به موجودیت،
 * تبدیل موجودیت تیکت به پاسخ API و تبدیل لیست‌های متناظر را بر عهده دارد.</p>
 *
 * <p>فیلدهایی مانند کد رهگیری ({@code trackingCode})، وضعیت اولیه ({@code status})،
 * و تخصیص دسته‌بندی ({@code category}) در لایه Service مدیریت و مقداردهی می‌شوند.</p>
 *
 * @author communication-team
 * @since 1.0.0
 * @see Ticket
 * @see TicketRequest
 * @see TicketResponse
 * @see BaseMapper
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

    // region DTO to Entity

    @Override
    @BeanMapping(ignoreUnmappedSourceProperties = "categoryId")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "trackingCode", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "resolvedAt", ignore = true)
    @Mapping(target = "closedAt", ignore = true)
    @Mapping(target = "replies", ignore = true)
    @Mapping(target = "histories", ignore = true)
    Ticket toEntity(TicketRequest request);

    // endregion

    // region Entity to DTO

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
    @Mapping(target = "categoryId", source = "category.id")
    TicketResponse toDto(Ticket entity);

    // endregion

    // region DTO List to Entity List

    @Override
    List<Ticket> toEntityList(List<TicketRequest> requestList);

    // endregion

    // region Entity List to DTO List

    @Override
    List<TicketResponse> toResponseList(List<Ticket> entityList);

    // endregion
}