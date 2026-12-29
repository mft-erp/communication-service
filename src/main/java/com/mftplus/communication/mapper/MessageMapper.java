package com.mftplus.communication.mapper;

import com.mftplus.communication.dto.request.MessageRequest;
import com.mftplus.communication.dto.response.MessageResponse;
import com.mftplus.communication.model.Message;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

/**
 * نگاشت بین موجودیت {@link Message} و DTOهای مربوط به آن.
 *
 * <p>این اینترفیس مسئولیت تبدیل درخواست‌های ارسال پیام به موجودیت،
 * تبدیل موجودیت پیام به پاسخ API و تبدیل لیست‌های متناظر را بر عهده دارد.</p>
 *
 * <p>شیء گفتگو ({@code conversation}) بر اساس شناسه ارسالی در لایه Service واکشی
 * و تنظیم می‌گردد و زمان‌های ارسال ({@code sentAt}) و ویرایش ({@code editedAt})
 * نیز در سمت سرور مدیریت می‌شوند.</p>
 *
 * @author communication-team
 * @since 1.0.0
 * @see Message
 * @see MessageRequest
 * @see MessageResponse
 * @see BaseMapper
 */
@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface MessageMapper extends BaseMapper<
        Message,
        MessageRequest,
        MessageResponse> {

    // region DTO to Entity

    @Override
    @BeanMapping(ignoreUnmappedSourceProperties = "conversationId")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "conversation", ignore = true)
    @Mapping(target = "sentAt", ignore = true)
    @Mapping(target = "editedAt", ignore = true)
    Message toEntity(MessageRequest request);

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
    @Mapping(target = "conversationId", source = "conversation.id")
    MessageResponse toDto(Message entity);

    // endregion

    // region DTO List to Entity List

    @Override
    List<Message> toEntityList(List<MessageRequest> requestList);

    // endregion

    // region Entity List to DTO List

    @Override
    List<MessageResponse> toResponseList(List<Message> entityList);

    // endregion
}
