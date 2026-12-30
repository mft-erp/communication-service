package com.mftplus.communication.mapper;

import com.mftplus.communication.dto.request.ConversationMemberRequest;
import com.mftplus.communication.dto.response.ConversationMemberResponse;
import com.mftplus.communication.model.ConversationMember;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;

/**
 * نگاشت بین موجودیت {@link ConversationMember} و DTOهای مربوط به آن.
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
    @Mapping(target = "lastReadAt", ignore = true)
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
            "version",
            "lastReadAt"
    })
    @Mapping(target = "conversationId", source = "conversation.id")
    @Mapping(target = "joinedAt", expression = "java(mapLocalDateTimeToInstant(entity.getJoinedAt()))")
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

    // Helper method for LocalDateTime -> Instant conversion
    default Instant mapLocalDateTimeToInstant(LocalDateTime dateTime) {
        return dateTime != null ? dateTime.toInstant(ZoneOffset.UTC) : null;
    }
}