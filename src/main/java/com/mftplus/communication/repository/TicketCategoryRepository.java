package com.mftplus.communication.repository;

import com.mftplus.communication.model.TicketCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TicketCategoryRepository extends JpaRepository<TicketCategory, UUID> {

    // یافتن دسته بندی بر اساس نام
    Optional<TicketCategory> findByName(String name);

    // بررسی تکراری نبودن نام دسته بندی
    boolean existsByName(String name);
}
