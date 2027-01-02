package project.notification.unit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.notification.infrastructures.repository.mail.InMemoryEmailService;
import project.notification.infrastructures.repository.notification.InMemoryNotificationRepository;
import project.notification.usecases.registrationnotificationusecase.SendRegistrationNotificationUseCase;


public class SendRegistrationNotificationUseCaseTest {
    private SendRegistrationNotificationUseCase useCase;
    private InMemoryEmailService emailService;
    private InMemoryNotificationRepository notificationRepository;

    @BeforeEach
    void setUp() {
        emailService = new InMemoryEmailService();
        notificationRepository = new InMemoryNotificationRepository();
        useCase = new SendRegistrationNotificationUseCase(emailService, notificationRepository);
    }

    @Test
    void testExecuteRegistrationNotification() {
    }

    @Test
    void testExecuteMultipleEvents() {

    }

    @Test
    void testExecuteWithDifferentUser() {

    }

}
