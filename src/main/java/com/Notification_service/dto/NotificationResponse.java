package com.Notification_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NotificationResponse {
    private Long id;
    private String userId;
    private String type;
    private String recipient;
    private String title;
    private String message;
    private String status;
    private boolean isRead;
    private LocalDateTime createdAt;
}
