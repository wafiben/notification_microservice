package project.notification.interfaces;

import org.project.event_managment.events.UserRegisteredEvent;

public interface RegistrationNotification {
    void execute(UserRegisteredEvent event);
}
