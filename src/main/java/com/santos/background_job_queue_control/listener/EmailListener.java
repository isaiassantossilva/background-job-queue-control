package com.santos.background_job_queue_control.listener;

import com.santos.background_job_queue_control.event.EmailCreatedEvent;
import com.santos.background_job_queue_control.service.EmailService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class EmailListener {

    private final EmailService emailService;

    public EmailListener(EmailService emailService) {
        this.emailService = emailService;
    }

    @RabbitListener(queues = "${rabbitmq.queues.emails.name}", concurrency = "${rabbitmq.queues.emails.concurrency}")
    public void onReceiveEmail(EmailCreatedEvent emailCreatedEvent) {
        this.emailService.sendToRecipient(emailCreatedEvent);
    }
}
