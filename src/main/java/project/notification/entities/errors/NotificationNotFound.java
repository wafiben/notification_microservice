package project.notification.entities.errors;

import org.springframework.http.HttpStatus;

public class NotificationNotFound extends BaseError {
    public NotificationNotFound() {
        super("NOTIFICATION_NOT_FOUND", HttpStatus.NOT_FOUND);
    }
}