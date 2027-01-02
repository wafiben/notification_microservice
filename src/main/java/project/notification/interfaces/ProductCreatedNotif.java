package project.notification.interfaces;

import project.notification.entities.events.ProductCreatedEvent;

public interface ProductCreatedNotif {
    void handle(ProductCreatedEvent event);
}
