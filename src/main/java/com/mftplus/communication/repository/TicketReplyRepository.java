package com.mftplus.communication.repository;

import com.mftplus.communication.model.TicketReply;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TicketReplyRepository extends JpaRepository<TicketReply, UUID> {

    // دریافت پاسخ های تیکت بر اساس زمان ارسال
    List<TicketReply> findByTicket_IdOrderByRepliedAtAsc(UUID ticketId);

    // دریافت پاسخ های ارسال شده توسط کاربر
    List<TicketReply> findBySenderUserId(UUID senderUserId);

}
