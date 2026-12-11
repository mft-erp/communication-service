package com.mftplus.communication.repository;

import com.mftplus.communication.model.TicketHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TicketHistoryRepository extends JpaRepository<TicketHistory, UUID> {

    // دریافت تاریخچه تغییرات یک تیکت بر اساس زمان
    List<TicketHistory> findAllByTicket_IdOrderByOccurredAtAsc(UUID ticketId);

    // دریافت سوابق عملیات انجام شده توسط کاربر
    List<TicketHistory> findByActorUserId(UUID actorUserId);
}
