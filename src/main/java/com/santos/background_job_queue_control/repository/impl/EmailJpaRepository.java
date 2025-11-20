package com.santos.background_job_queue_control.repository.impl;

import com.santos.background_job_queue_control.entity.Email;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailJpaRepository extends JpaRepository<Email, Long> {
}
