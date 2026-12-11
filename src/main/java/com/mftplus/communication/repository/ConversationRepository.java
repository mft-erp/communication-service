package com.mftplus.communication.repository;

import com.mftplus.communication.enums.ConversationType;
import com.mftplus.communication.model.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ConversationRepository extends JpaRepository<Conversation, UUID> {

    //جستجو گفتگوهای ایجاد شده توسط یک کاربر
    List<Conversation> findByCreatedByUserId(UUID createdByUserId);

    // جستجو گفتگوها بر اساس نوع گفتگو
    List<Conversation> findByType(ConversationType type);

    // جستجو گفتگو بر اساس عنوان
    List<Conversation> findByTitleContainingIgnoreCase(String title);


}
