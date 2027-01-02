package project.notification.entities.events;


public record ProductCreatedEvent(String eventId,
                                  String eventType,
                                  String createdAt,
                                  String productName,
                                  String categoryName) {
}

