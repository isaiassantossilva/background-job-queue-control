package com.santos.background_job_queue_control.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.santos.background_job_queue_control.config.property.QueueProperty;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Bean
    @ConfigurationProperties(prefix = "rabbitmq.queues.emails")
    public QueueProperty emailQueueProperty() {
        return new QueueProperty();
    }

    @Bean
    public Queue emailQueue(@Qualifier("emailQueueProperty") QueueProperty property) {
        return QueueBuilder.durable(property.getName()).build();
    }

    @Bean
    public MessageConverter messageConverter(ObjectMapper mapper) {
        return new Jackson2JsonMessageConverter(mapper);
    }
}
