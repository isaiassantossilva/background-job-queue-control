package com.santos.background_job_queue_control.event;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmailCreatedEvent {
    private Long id;
}
