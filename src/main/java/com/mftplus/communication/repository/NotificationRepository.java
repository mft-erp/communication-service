package com.mftplus.communication.repository;

import com.mftplus.communication.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, UUID> {

    // دریافت اعلان های یک کاربر
    List<Notification> findAllByRecipientUserId(UUID recipientUserId);

    //دیافت اعلان های خوانده نشده ی یک کاربر
    List<Notification> findAllByRecipientUserIdAndReadFalse(UUID recipientUserId);

}
