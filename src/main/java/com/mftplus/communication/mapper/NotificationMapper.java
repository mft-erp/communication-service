package com.mftplus.communication.mapper;

import com.mftplus.communication.dto.request.NotificationRequest;
import com.mftplus.communication.dto.response.NotificationResponse;
import com.mftplus.communication.model.Notification;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

/**
 * نگاشت بین موجودیت {@link Notification} و DTOهای مربوط به آن.
 *
 * <p>این اینترفیس مسئولیت تبدیل درخواست‌های ایجاد اعلان سیستمی به موجودیت،
 * تبدیل موجودیت اعلان به پاسخ API و تبدیل لیست‌های متناظر را بر عهده دارد.</p>
 *
 * <p>وضعیت اولیه خوانده شدن ({@code read}) و زمان خوانده شدن ({@code readAt})
 * در لایه سرویس و متناسب با چرخه عمر اعلان تعیین و مدیریت می‌گردند.</p>
 *
 * @author communication-team
 * @since 1.0.0
 * @see Notification
 * @see NotificationRequest
 * @see NotificationResponse
 * @see BaseMapper
 */
@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface NotificationMapper extends BaseMapper<
        Notification,
        NotificationRequest,
        NotificationResponse> {

    // region DTO to Entity

    @Override
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "read", ignore = true)
    @Mapping(target = "readAt", ignore = true)
    Notification toEntity(NotificationRequest request);

    // endregion

    // region Entity to DTO

    @Override
    @BeanMapping(ignoreUnmappedSourceProperties = {
            "createdBy",
            "lastModifiedAt",
            "lastModifiedBy",
            "deletedAt",
            "deleted",
            "version"
    })
    NotificationResponse toDto(Notification entity);

    // endregion

    // region DTO List to Entity List

    @Override
    List<Notification> toEntityList(List<NotificationRequest> requestList);

    // endregion

    // region Entity List to DTO List

    @Override
    List<NotificationResponse> toResponseList(List<Notification> entityList);

    // endregion
}