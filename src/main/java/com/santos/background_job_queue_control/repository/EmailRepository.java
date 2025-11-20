package com.santos.background_job_queue_control.repository;

import com.santos.background_job_queue_control.entity.Email;

import java.util.Optional;

public interface EmailRepository {
    void save(Email email);
    Optional<Email> findById(Long id);
}
