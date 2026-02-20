package com.Notification_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationRequest {
    private String userId; // Optional: to link notification to a user

    @NotBlank(message = "Type is required (e.g., EMAIL, SMS, PUSH)")
    private String type;

    @NotBlank(message = "Recipient is required")
    private String to;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Message is required")
    private String message;
}
