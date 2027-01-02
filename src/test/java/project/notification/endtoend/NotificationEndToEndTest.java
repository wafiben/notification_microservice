package project.notification.endtoend;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import project.notification.config.Endpoints;
import project.notification.entities.Notification;
import project.notification.interfaces.NotificationRepository;
import project.notification.usecases.notification.GetNotificationHistoryUseCase;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class NotificationEndToEndTest extends AbstractIntegrationTest {
    private RestTemplate restTemplate;

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private GetNotificationHistoryUseCase getNotificationHistoryUseCase;

    @BeforeEach
    void Instance() {
        restTemplate = new RestTemplate();
    }

    @AfterEach
    void tearDown() {
        notificationRepository.deleteAll();
    }

    @Test
    void shouldGetNotifications() {
        // ARRANGE
        notificationRepository.save(
                new Notification(
                        UUID.randomUUID().toString(),
                        "PRODUCT_CREATED")
        );
        // ACT
        ResponseEntity<String> response = restTemplate.getForEntity(
                baseUrl() + Endpoints.GET_NOTIFICATIONS, String.class);

        // ASSERT POST
        assertEquals(200, response.getStatusCode().value());
        // ASSERT
        assertEquals(200, response.getStatusCode().value());
        assertTrue(response.getBody().contains("PRODUCT_CREATED"));
    }

    @Test
    void shouldThrowErrorWhenNotificaionsIsEmpty() {
        //no saving entities
        HttpClientErrorException exception = assertThrows(
                HttpClientErrorException.class,
                () -> restTemplate.getForEntity(
                        baseUrl() + Endpoints.GET_NOTIFICATIONS,
                        String.class
                )
        );

        assertEquals(404, exception.getStatusCode().value());
        assertTrue(exception.getResponseBodyAsString()
                .contains("NOTIFICATION_NOT_FOUND"));
    }
}
