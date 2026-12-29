package com.mftplus.communication.mapper;

import com.mftplus.communication.dto.request.ConversationMemberRequest;
import com.mftplus.communication.dto.response.ConversationMemberResponse;
import com.mftplus.communication.model.ConversationMember;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

/**
 * نگاشت بین موجودیت {@link ConversationMember} و DTOهای مربوط به آن.
 *
 * <p>این اینترفیس مسئولیت تبدیل درخواست‌های افزودن عضو به گفتگو به موجودیت،
 * تبدیل موجودیت عضو به پاسخ API و تبدیل لیست‌های متناظر را بر عهده دارد.</p>
 *
 * <p>شیء گفتگو ({@code conversation}) بر اساس شناسه ارسالی در لایه Service مقداردهی
 * شده و زمان پیوستن ({@code joinedAt}) نیز در سمت سرور ثبت می‌گردد.</p>
 *
 * @author communication-team
 * @since 1.0.0
 * @see ConversationMember
 * @see ConversationMemberRequest
 * @see ConversationMemberResponse
 * @see BaseMapper
 */
@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface ConversationMemberMapper extends BaseMapper<
        ConversationMember,
        ConversationMemberRequest,
        ConversationMemberResponse> {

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
    @Mapping(target = "joinedAt", ignore = true)
    @Mapping(target = "leftAt", ignore = true)
    ConversationMember toEntity(ConversationMemberRequest request);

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
    ConversationMemberResponse toDto(ConversationMember entity);

    // endregion

    // region DTO List to Entity List

    @Override
    List<ConversationMember> toEntityList(List<ConversationMemberRequest> requestList);

    // endregion

    // region Entity List to DTO List

    @Override
    List<ConversationMemberResponse> toResponseList(List<ConversationMember> entityList);

    // endregion
}