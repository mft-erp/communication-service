package com.mftplus.communication.repository;

import com.mftplus.communication.enums.TicketStatus;
import com.mftplus.communication.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, UUID> {

    // پیدا کردن تیکت بر اساس شماره
    Optional<Ticket> findByTicketNumber (String ticketNumber);

    // لیست تیکت های ثبت شده توسط کاربر
    List<Ticket> findByRequesterUserId (UUID requesterUserId);

    // لیست تیکت های ارجاع شده به پشتیبان
    List<Ticket> findAllByAssignedToUserId (UUID assignedToUserId);

    // فیلتر تیکت ها بر اساس وضعیت
    List<Ticket> findByStatus(TicketStatus status);
}
