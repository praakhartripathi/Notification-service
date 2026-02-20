package com.Notification_service.service;

import com.Notification_service.dto.NotificationRequest;
import com.Notification_service.dto.NotificationResponse;
import java.util.List;

public interface NotificationService {
    NotificationResponse sendNotification(NotificationRequest request);
    NotificationResponse sendEmail(NotificationRequest request);
    NotificationResponse sendSms(NotificationRequest request);
    NotificationResponse sendPush(NotificationRequest request);
    List<NotificationResponse> getNotificationHistory(String userId, String status);
    NotificationResponse getNotificationById(Long id);
    NotificationResponse retryNotification(Long id);
    NotificationResponse markAsRead(Long id);
}
