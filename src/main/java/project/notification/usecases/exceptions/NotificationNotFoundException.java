package project.notification.usecases.exceptions;

public class NotificationNotFoundException extends RuntimeException {

    private static final String NOT_FOUND = "NOT_FOUND";

    public NotificationNotFoundException() {
        super(NOT_FOUND);
    }
}
