package project.notification.usecases.registrationnotificationusecase;

import org.project.event_managment.events.UserRegisteredEvent;
import org.springframework.stereotype.Service;
import project.notification.entities.Notification;
import project.notification.enums.NotificationMessage;
import project.notification.interfaces.EmailService;
import project.notification.interfaces.NotificationRepository;
import project.notification.interfaces.RegistrationNotification;

@Service
public class SendRegistrationNotificationUseCase implements RegistrationNotification {

    private final EmailService emailService;
    private final NotificationRepository notificationRepository;

    public SendRegistrationNotificationUseCase(EmailService emailService,
                                               NotificationRepository notificationRepository) {
        this.emailService = emailService;
        this.notificationRepository = notificationRepository;
    }

    public void execute(UserRegisteredEvent event) {
        String email = event.getEmail();
        String username = event.getUsername();
        String subject = "Welcome to our platform!";
        String body = "Hi " + username + ", thank you for registering!";

        emailService.sendRegistrationEmail(email, subject, body);
        notificationRepository.save(new Notification(event.getUserId(), NotificationMessage.REGISTRATION_EMAIL_SENT.name()));
    }
}
