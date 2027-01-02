package project.notification.consumers;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import project.notification.entities.events.ProductCreatedEvent;
import project.notification.infrastructures.config.RabbitMQConfig;
import project.notification.interfaces.ProductCreatedNotif;

@Component
public class ProductCreatedConsumer {

    private ProductCreatedNotif productCreatedNotif;

    @RabbitListener(queues = RabbitMQConfig.PRODUCT_CREATED_QUEUE)
    public void consume(ProductCreatedEvent event) {
        productCreatedNotif.handle(event);
    }
}
