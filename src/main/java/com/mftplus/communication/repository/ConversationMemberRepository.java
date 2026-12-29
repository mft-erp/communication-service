package com.mftplus.communication.repository;

import com.mftplus.communication.model.ConversationMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository مربوط به موجودیت ConversationMember.
 *
 * <p>این Repository وظیفه ارتباط با جدول conversation_members
 * و انجام عملیات مربوط به اعضای مکالمه را بر عهده دارد.</p>
 */
@Repository
public interface ConversationMemberRepository extends JpaRepository<ConversationMember, UUID> {

    /**
     * بررسی می‌کند که آیا کاربر مشخص‌شده عضو مکالمه مشخص‌شده هست یا خیر
     */
    boolean existsByConversation_IdAndUserId(UUID conversationId, UUID userId);

    /**
     * پیدا کردن رکورد عضویت یک کاربر مشخص در یک مکالمه مشخص.
     * خروجی داخل Optional است چون ممکن است چنین کاربری در این چت نباشد.
     */
    Optional<ConversationMember> findByConversation_IdAndUserId(UUID conversationId, UUID userId);

    /**
     * تمام اعضای یک مکالمه مشخص را برمی‌گرداند (لیست اعضا).
     */
    List<ConversationMember> findByConversation_Id(UUID conversationId);

    /**
     * تمام مکالماتی که یک کاربر در آن‌ها عضو است را برمی‌گرداند.
     */
    List<ConversationMember> findByUserId(UUID userId);
}