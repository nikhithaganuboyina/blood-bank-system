package com.bloodbank.service;

import com.bloodbank.entity.Notification;
import java.util.List;

public interface NotificationService {
    Notification createNotification(Notification notification);
    List<Notification> getNotificationsByUser(Integer userId);
    List<Notification> getUnreadNotificationsByUser(Integer userId);
    void markAsRead(Integer id);
}
