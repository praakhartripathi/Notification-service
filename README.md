# Notification Service

A Spring Boot application for sending and managing notifications via Email, SMS, and Push.

## Features

*   **Send Notifications**: Support for Email, SMS, and Push notifications.
*   **Notification History**: Retrieve notification history for a user.
*   **Get Notification**: Retrieve details of a specific notification.
*   **Retry Mechanism**: Retry failed notifications.
*   **Read Status**: Mark notifications as read (useful for in-app notifications).

## API Endpoints

### 1. Send Notification
**POST** `/api/notifications`

Request Body:
```json
{
  "userId": "123",
  "type": "EMAIL",
  "to": "user@example.com",
  "title": "Welcome",
  "message": "Welcome to our service!"
}
```
*   `type` can be `EMAIL`, `SMS`, or `PUSH`.

### 2. Send Email (Specific)
**POST** `/api/notifications/email`

Request Body: Same as above (type is automatically set to EMAIL).

### 3. Send SMS (Specific)
**POST** `/api/notifications/sms`

Request Body: Same as above (type is automatically set to SMS).

### 4. Send Push (Specific)
**POST** `/api/notifications/push`

Request Body: Same as above (type is automatically set to PUSH).

### 5. Get Notification History
**GET** `/api/notifications?userId={userId}&status={status}`

*   `userId` (required): The ID of the user.
*   `status` (optional): Filter by status (e.g., `SUCCESS`, `FAILED`, `PENDING`).

### 6. Get Single Notification
**GET** `/api/notifications/{id}`

### 7. Retry Failed Notification
**POST** `/api/notifications/{id}/retry`

*   Retries sending a notification only if its status is `FAILED`.

### 8. Mark Notification as Read
**PUT** `/api/notifications/{id}/read`

*   Marks a notification as read.

## Technologies Used

*   Java 17
*   Spring Boot 3
*   Spring Data JPA
*   H2 Database (Default) / MySQL (Configurable)
*   Java Mail Sender
*   Lombok
*   Docker

## Getting Started

### Prerequisites

*   Java 17 or higher
*   Maven

### Build and Run

1.  Clone the repository:
    ```bash
    git clone https://github.com/praakhartripathi/Notification-service.git
    ```
2.  Navigate to the project directory:
    ```bash
    cd Notification-service
    ```
3.  Build the project:
    ```bash
    ./mvnw clean install
    ```
4.  Run the application:
    ```bash
    ./mvnw spring-boot:run
    ```

The application will start on `http://localhost:8080`.

## Docker Support

You can also run the application using Docker Compose:

```bash
docker-compose up --build
```
