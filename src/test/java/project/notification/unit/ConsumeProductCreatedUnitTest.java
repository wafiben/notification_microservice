package project.notification.unit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.notification.infrastructures.repository.notification.InMemoryNotificationRepository;
import project.notification.interfaces.NotificationRepository;
import project.notification.interfaces.ProductCreatedNotif;
import project.notification.usecases.notification.NotificationUseCaseHandelProductCreated;


public class ConsumeProductCreatedUnitTest {

    private ProductCreatedNotif productCreatedNotifUsecase;

    private NotificationRepository notificationRepository;



    @BeforeEach
    void setUp() {
        this.notificationRepository = new InMemoryNotificationRepository();
        this.productCreatedNotifUsecase = new NotificationUseCaseHandelProductCreated(notificationRepository);
    }

    @Test
    void SaveAndLunchProductCreatedNotif() {


    }
}