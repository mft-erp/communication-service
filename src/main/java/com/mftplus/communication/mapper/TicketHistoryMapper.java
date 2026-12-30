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
    @Mapping(target = "occurredAt", ignore = true)
    @Mapping(target = "description", source = "details")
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
    @Mapping(target = "details", source = "description")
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