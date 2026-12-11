package com.mftplus.communication.repository;

import com.mftplus.communication.model.Conversation;
import com.mftplus.communication.model.ConversationMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ConversationMemberRepository extends JpaRepository<ConversationMember, UUID> {

    // بررسی عضویت کاربر
    boolean existsConversation_IdAndUserId(UUID conversationId, UUID userId);

    // دیافت اعضای گفتگو
    List<ConversationMember> findByConversation_Id(UUID conversationId);

    // دریافت عضویت های ثبت شده برای یک کاربر
    List<ConversationMember>findByUserId(UUID userId);


}
