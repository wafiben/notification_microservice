package project.notification.infrastructures.repository.notification;


import jakarta.persistence.*;

@Entity
@Table(name = "notifications")
public class NotificationObj {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "message", nullable = false)
    private String message;

    public NotificationObj() {
    }

    public NotificationObj(String id, String message) {
        this.id = getId();
        this.message = message;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}