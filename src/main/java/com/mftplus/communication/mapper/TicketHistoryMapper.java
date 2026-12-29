package com.mftplus.communication.mapper;

import com.mftplus.communication.dto.request.TicketHistoryRequest;
import com.mftplus.communication.dto.response.TicketHistoryResponse;
import com.mftplus.communication.model.TicketHistory;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

/**
 * نگاشت بین موجودیت {@link TicketHistory} و DTOهای مربوط به آن.
 *
 * <p>این اینترفیس مسئولیت تبدیل درخواست‌های ثبت تغییرات تیکت به موجودیت،
 * تبدیل موجودیت تاریخچه به پاسخ API و تبدیل لیست‌های متناظر را بر عهده دارد.</p>
 *
 * <p>شناسه تیکت ({@code ticketId}) در لایه Service پردازش شده و شیء تیکت متناظر به آن انتساب داده می‌شود.
 * زمان تغییر وضعیت ({@code changedAt}) نیز در سمت سرور تنظیم می‌گردد.</p>
 *
 * @author communication-team
 * @since 1.0.0
 * @see TicketHistory
 * @see TicketHistoryRequest
 * @see TicketHistoryResponse
 * @see BaseMapper
 */
@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface TicketHistoryMapper extends BaseMapper<
        TicketHistory,
        TicketHistoryRequest,
        TicketHistoryResponse> {

    // region DTO to Entity

    @Override
    @BeanMapping(ignoreUnmappedSourceProperties = "ticketId")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "ticket", ignore = true)
    @Mapping(target = "changedAt", ignore = true)
    TicketHistory toEntity(TicketHistoryRequest request);

    // endregion

    // region Entity to DTO

    @Override
    @BeanMapping(ignoreUnmappedSourceProperties = {
            "createdAt",
            "createdBy",
            "lastModifiedAt",
            "lastModifiedBy",
            "deletedAt",
            "deleted",
            "version"
    })
    @Mapping(target = "ticketId", source = "ticket.id")
    TicketHistoryResponse toDto(TicketHistory entity);

    // endregion

    // region DTO List to Entity List

    @Override
    List<TicketHistory> toEntityList(List<TicketHistoryRequest> requestList);

    // endregion

    // region Entity List to DTO List

    @Override
    List<TicketHistoryResponse> toResponseList(List<TicketHistory> entityList);

    // endregion
}