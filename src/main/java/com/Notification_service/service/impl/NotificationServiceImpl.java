package com.Notification_service.service.impl;

import com.Notification_service.dto.NotificationRequest;
import com.Notification_service.dto.NotificationResponse;
import com.Notification_service.entity.Notification;
import com.Notification_service.repository.NotificationRepository;
import com.Notification_service.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final JavaMailSender mailSender;

    @Override
    public NotificationResponse sendNotification(NotificationRequest request) {
        Notification notification = createNotificationEntity(request);
        return processNotification(notification);
    }

    @Override
    public NotificationResponse sendEmail(NotificationRequest request) {
        request.setType("EMAIL");
        Notification notification = createNotificationEntity(request);
        return processNotification(notification);
    }

    @Override
    public NotificationResponse sendSms(NotificationRequest request) {
        request.setType("SMS");
        Notification notification = createNotificationEntity(request);
        return processNotification(notification);
    }

    @Override
    public NotificationResponse sendPush(NotificationRequest request) {
        request.setType("PUSH");
        Notification notification = createNotificationEntity(request);
        return processNotification(notification);
    }

    @Override
    public List<NotificationResponse> getNotificationHistory(String userId, String status) {
        List<Notification> notifications;
        if (status != null && !status.isEmpty()) {
            notifications = notificationRepository.findByUserIdAndStatus(userId, status);
        } else {
            notifications = notificationRepository.findByUserId(userId);
        }
        return notifications.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public NotificationResponse getNotificationById(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found with id: " + id));
        return mapToResponse(notification);
    }

    @Override
    public NotificationResponse retryNotification(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found with id: " + id));
        
        if (!"FAILED".equals(notification.getStatus())) {
            throw new RuntimeException("Only failed notifications can be retried");
        }

        return processNotification(notification);
    }

    @Override
    public NotificationResponse markAsRead(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found with id: " + id));
        
        notification.setRead(true);
        return mapToResponse(notificationRepository.save(notification));
    }

    private NotificationResponse processNotification(Notification notification) {
        try {
            if ("EMAIL".equalsIgnoreCase(notification.getType())) {
                sendEmailMessage(notification.getRecipient(), notification.getTitle(), notification.getMessage());
                notification.setStatus("SUCCESS");
            } else if ("SMS".equalsIgnoreCase(notification.getType())) {
                sendSmsMessage(notification.getRecipient(), notification.getMessage());
                notification.setStatus("SUCCESS");
            } else if ("PUSH".equalsIgnoreCase(notification.getType())) {
                sendPushMessage(notification.getRecipient(), notification.getTitle(), notification.getMessage());
                notification.setStatus("SUCCESS");
            } else {
                notification.setStatus("FAILED");
            }
        } catch (Exception e) {
            notification.setStatus("FAILED");
        }
        return mapToResponse(notificationRepository.save(notification));
    }

    private Notification createNotificationEntity(NotificationRequest request) {
        return Notification.builder()
                .userId(request.getUserId())
                .type(request.getType())
                .recipient(request.getTo())
                .title(request.getTitle())
                .message(request.getMessage())
                .status("PENDING")
                .build();
    }

    private NotificationResponse mapToResponse(Notification notification) {
        return NotificationResponse.builder()
                .id(notification.getId())
                .userId(notification.getUserId())
                .type(notification.getType())
                .recipient(notification.getRecipient())
                .title(notification.getTitle())
                .message(notification.getMessage())
                .status(notification.getStatus())
                .isRead(notification.isRead())
                .createdAt(notification.getCreatedAt())
                .build();
    }

    private void sendEmailMessage(String to, String subject, String body) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        mailSender.send(message);
    }

    private void sendSmsMessage(String to, String body) {
        System.out.println("Sending SMS to " + to + ": " + body);
    }

    private void sendPushMessage(String to, String title, String body) {
        System.out.println("Sending Push to " + to + " [" + title + "]: " + body);
    }
}
