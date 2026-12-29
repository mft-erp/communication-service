package com.mftplus.communication.mapper;

import com.mftplus.communication.dto.request.ConversationRequest;
import com.mftplus.communication.dto.response.ConversationResponse;
import com.mftplus.communication.model.Conversation;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

/**
 * نگاشت بین موجودیت {@link Conversation} و DTOهای مربوط به آن.
 *
 * <p>این اینترفیس مسئولیت تبدیل درخواست‌های ایجاد و ویرایش گفتگو
 * به موجودیت، تبدیل موجودیت گفتگو به پاسخ API و تبدیل لیست‌های متناظر
 * را بر عهده دارد.</p>
 *
 * <p>اعضا و پیام‌های گفتگو در سرویس‌های مربوط به خود مدیریت می‌شوند
 * و در زمان تبدیل درخواست گفتگو به موجودیت، توسط این Mapper مقداردهی نمی‌شوند.</p>
 *
 * @author communication-team
 * @since 1.0.0
 * @see Conversation
 * @see ConversationRequest
 * @see ConversationResponse
 * @see BaseMapper
 */
@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface ConversationMapper extends BaseMapper<
        Conversation,
        ConversationRequest,
        ConversationResponse> {

    // region DTO to Entity

    /**
     * تبدیل درخواست گفتگو به موجودیت گفتگو.
     *
     * <p>فیلدهای پایه و مجموعه‌های وابسته در این مرحله مقداردهی نمی‌شوند
     * و توسط سیستم یا سرویس‌های مربوطه مدیریت خواهند شد.</p>
     *
     * @param request درخواست ایجاد گفتگو
     * @return موجودیت تبدیل‌شده گفتگو
     */
    @Override
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "members", ignore = true)
    @Mapping(target = "messages", ignore = true)
    Conversation toEntity(ConversationRequest request);

    // endregion

    // region Entity to DTO

    /**
     * تبدیل موجودیت گفتگو به پاسخ API.
     *
     * <p>فیلدهای ممیزی غیرضروری و روابط گفتگو در این پاسخ
     * مستقیماً برگردانده نمی‌شوند.</p>
     *
     * @param entity موجودیت گفتگو
     * @return پاسخ تبدیل‌شده گفتگو
     */
    @Override
    @BeanMapping(ignoreUnmappedSourceProperties = {
            "createdBy",
            "lastModifiedAt",
            "lastModifiedBy",
            "deletedAt",
            "deleted",
            "version",
            "members",
            "messages"
    })
    ConversationResponse toDto(Conversation entity);

    // endregion

    // region DTO List to Entity List

    /**
     * تبدیل فهرست درخواست‌های گفتگو به فهرست موجودیت‌ها.
     *
     * @param requestList فهرست درخواست‌های گفتگو
     * @return فهرست موجودیت‌های گفتگو
     */
    @Override
    List<Conversation> toEntityList(List<ConversationRequest> requestList);

    // endregion

    // region Entity List to DTO List

    /**
     * تبدیل فهرست موجودیت‌های گفتگو به فهرست پاسخ‌ها.
     *
     * @param entityList فهرست موجودیت‌های گفتگو
     * @return فهرست پاسخ‌های گفتگو
     */
    @Override
    List<ConversationResponse> toResponseList(List<Conversation> entityList);

    // endregion
}