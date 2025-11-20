package com.santos.background_job_queue_control.service;

import com.santos.background_job_queue_control.dto.EmailDTO;
import com.santos.background_job_queue_control.event.EmailCreatedEvent;
import com.santos.background_job_queue_control.entity.Email;
import com.santos.background_job_queue_control.gateway.QueueGateway;
import com.santos.background_job_queue_control.repository.EmailRepository;
import com.santos.background_job_queue_control.util.ThreadUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class EmailService {

    private final EmailRepository emailRepository;
    private final QueueGateway queueGateway;

    @Value("${rabbitmq.queues.emails.name}")
    private String emailQueueName;

    public EmailService(
            EmailRepository emailRepository,
            QueueGateway queueGateway
    ) {
        this.emailRepository = emailRepository;
        this.queueGateway = queueGateway;
    }

    public void createAndSendToQueue(EmailDTO emailDTO) {
        log.info("Creating email to: '{}'", emailDTO.getRecipient());

        Email email = Email.create(emailDTO.getRecipient(), emailDTO.getSubject(), emailDTO.getBody());
        this.emailRepository.save(email);

        EmailCreatedEvent emailCreatedEvent = new EmailCreatedEvent(email.getId());

        this.queueGateway.sendToQueue(this.emailQueueName, emailCreatedEvent);
    }

    public void sendToRecipient(EmailCreatedEvent emailCreatedEvent) {
        log.info("Sending email id '{}' to recipient", emailCreatedEvent.getId());

        Email email = this.emailRepository.findById(emailCreatedEvent.getId())
                .orElseThrow(() -> new IllegalArgumentException("Email not found"));

        ThreadUtil.sleepSeconds(2); // Simulating email sending delay

        log.info("Email sent to: '{}' with subject: '{}' and body: '{}'", email.getRecipient(), email.getSubject(), email.getBody());

        email.setStatus(Email.Status.SENT);

        this.emailRepository.save(email);
    }
}
