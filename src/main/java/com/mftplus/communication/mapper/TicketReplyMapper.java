package com.mftplus.communication.mapper;

import com.mftplus.communication.dto.request.TicketReplyRequest;
import com.mftplus.communication.dto.response.TicketReplyResponse;
import com.mftplus.communication.model.TicketReply;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

/**
 * نگاشت بین موجودیت {@link TicketReply} و DTOهای مربوط به آن.
 *
 * <p>این اینترفیس مسئولیت تبدیل درخواست‌های ثبت پاسخ تیکت به موجودیت،
 * تبدیل موجودیت پاسخ تیکت به پاسخ API و تبدیل لیست‌های مربوطه را بر عهده دارد.</p>
 *
 * <p>شناسه تیکت ({@code ticketId}) در لایه Service پردازش و موجودیت مربوطه
 * به پاسخ تخصیص داده می‌شود. زمان ارسال ({@code sentAt}) نیز در سمت سرور مقداردهی خواهد شد.</p>
 *
 * @author communication-team
 * @since 1.0.0
 * @see TicketReply
 * @see TicketReplyRequest
 * @see TicketReplyResponse
 * @see BaseMapper
 */
@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface TicketReplyMapper extends BaseMapper<
        TicketReply,
        TicketReplyRequest,
        TicketReplyResponse> {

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
    @Mapping(target = "sentAt", ignore = true)
    TicketReply toEntity(TicketReplyRequest request);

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
    TicketReplyResponse toDto(TicketReply entity);

    // endregion

    // region DTO List to Entity List

    @Override
    List<TicketReply> toEntityList(List<TicketReplyRequest> requestList);

    // endregion

    // region Entity List to DTO List

    @Override
    List<TicketReplyResponse> toResponseList(List<TicketReply> entityList);

    // endregion
}