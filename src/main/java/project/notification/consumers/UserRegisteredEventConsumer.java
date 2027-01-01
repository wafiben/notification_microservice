package project.notification.consumers;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import project.notification.usecases.registrationnotificationusecase.SendRegistrationNotificationUseCase;

@Service
public class UserRegisteredEventConsumer {

//    private final SendRegistrationNotificationUseCase useCase;
//
//    public UserRegisteredEventConsumer(SendRegistrationNotificationUseCase useCase) {
//        this.useCase = useCase;
//    }
//
//    @RabbitListener(queues = RabbitMQConfig.NOTIFICATION_QUEUE)
//    public void consume(UserRegisteredEvent event) {
//        useCase.execute(event);
//    }

}
