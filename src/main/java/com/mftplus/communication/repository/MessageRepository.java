package com.mftplus.communication.repository;

import com.mftplus.communication.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MessageRepository extends JpaRepository<Message, UUID> {

    // دریافت پیام های گفتگو
    List<Message> findAllByConversation_Id(UUID conversationId);

    // دریافت پیام های ارسال شده توسط کاربر
    List<Message> findBySenderUserId(UUID senderUserId);
}
