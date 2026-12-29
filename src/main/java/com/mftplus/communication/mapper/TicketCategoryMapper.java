package com.mftplus.communication.mapper;

import com.mftplus.communication.dto.request.TicketCategoryRequest;
import com.mftplus.communication.dto.response.TicketCategoryResponse;
import com.mftplus.communication.model.TicketCategory;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

/**
 * نگاشت بین موجودیت {@link TicketCategory} و DTOهای مربوط به آن.
 *
 * <p>این اینترفیس مسئولیت تبدیل درخواست‌های ایجاد دسته‌بندی تیکت به موجودیت،
 * تبدیل موجودیت دسته‌بندی به پاسخ API و تبدیل لیست‌های متناظر را بر عهده دارد.</p>
 *
 * <p>فیلدهای فنی و ممیزی ارث‌بری‌شده از {@code BaseEntity} در هنگام ساخت
 * موجودیت نادیده گرفته می‌شوند و مدیریت آن‌ها بر عهده پایگاه داده و JPA است.</p>
 *
 * @author communication-team
 * @since 1.0.0
 * @see TicketCategory
 * @see TicketCategoryRequest
 * @see TicketCategoryResponse
 * @see BaseMapper
 */
@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface TicketCategoryMapper extends BaseMapper<
        TicketCategory,
        TicketCategoryRequest,
        TicketCategoryResponse> {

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
    TicketCategory toEntity(TicketCategoryRequest request);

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
    TicketCategoryResponse toDto(TicketCategory entity);

    // endregion

    // region DTO List to Entity List

    @Override
    List<TicketCategory> toEntityList(List<TicketCategoryRequest> requestList);

    // endregion

    // region Entity List to DTO List

    @Override
    List<TicketCategoryResponse> toResponseList(List<TicketCategory> entityList);

    // endregion
}