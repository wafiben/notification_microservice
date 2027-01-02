package project.notification.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import project.notification.config.Endpoints;
import project.notification.controllers.dto.NotificationResponse;
import project.notification.usecases.exceptions.NotificationNotFoundException;
import project.notification.usecases.notification.GetNotificationHistoryUseCase;

import java.util.List;

@RestController
@RequestMapping(Endpoints.GET_NOTIFICATIONS)
public class NotificationController {
    
    private final GetNotificationHistoryUseCase notificationHistoryUseCase;

    public NotificationController(GetNotificationHistoryUseCase notificationHistoryUseCase) {
        this.notificationHistoryUseCase = notificationHistoryUseCase;
    }

    @GetMapping
    public List<NotificationResponse> getNotifications() {
        return notificationHistoryUseCase
                .getNotifications()
                .stream()
                .map(n -> new NotificationResponse(n.id(), n.getMessage()))
                .toList();
    }
}
