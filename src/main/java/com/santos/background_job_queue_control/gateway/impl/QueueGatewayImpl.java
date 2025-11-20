package com.santos.background_job_queue_control.gateway.impl;

import com.santos.background_job_queue_control.gateway.QueueGateway;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class QueueGatewayImpl implements QueueGateway {
    
    private final RabbitTemplate rabbitTemplate;

    public QueueGatewayImpl(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void sendToQueue(String queueName, Object message) {
        log.info("Sending message: {} to queue: {}", message, queueName);
        this.rabbitTemplate.convertAndSend(queueName, message);
    }
}
