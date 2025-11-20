package com.santos.background_job_queue_control.gateway;

public interface QueueGateway {
    void sendToQueue(String queueName, Object message);
}
