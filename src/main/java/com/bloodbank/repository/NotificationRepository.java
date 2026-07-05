package com.bloodbank.repository;

import com.bloodbank.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Integer> {
    List<Notification> findByUserIdOrderByDateDesc(Integer userId);
    List<Notification> findByUserIdAndIsReadFalse(Integer userId);
}
