package com.santos.background_job_queue_control.controller;

import com.santos.background_job_queue_control.dto.EmailDTO;
import com.santos.background_job_queue_control.service.EmailService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.stream.IntStream;

@RestController
@RequestMapping("/emails")
public class EmailController {

    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping
    public void createEmail(@RequestBody EmailDTO emailDTO) {
        for (int i = 0; i < 1000; i++) {
            this.emailService.createAndSendToQueue(new EmailDTO(
                    emailDTO.getRecipient() + " " + i,
                    emailDTO.getSubject() + " " + i,
                    emailDTO.getBody() + " " + i
            ));
        }
    }
}
