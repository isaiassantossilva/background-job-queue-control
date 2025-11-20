package com.santos.background_job_queue_control.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Table(name = "emails")
@Entity(name = "Email")
public class Email {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "recipient")
    private String recipient;

    @Column(name = "subject")
    private String subject;

    @Column(name = "body")
    private String body;

    @Setter
    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

    public Email() {
    }

    public Email(String recipient, String subject, String body, Status status) {
        this.recipient = recipient;
        this.subject = subject;
        this.body = body;
        this.status = status;
    }

    public static Email create(String recipient, String subject, String body) {
        return new Email(recipient, subject, body, Status.PENDING);
    }

    public enum Status {
        PENDING,
        SENT,
        FAILED
    }
}
