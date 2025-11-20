package com.santos.background_job_queue_control.repository.impl;

import com.santos.background_job_queue_control.entity.Email;
import com.santos.background_job_queue_control.repository.EmailRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class EmailRepositoryImpl implements EmailRepository {

    private final EmailJpaRepository emailJpaRepository;

    public EmailRepositoryImpl(EmailJpaRepository emailJpaRepository) {
        this.emailJpaRepository = emailJpaRepository;
    }

    @Override
    public void save(Email email) {
        this.emailJpaRepository.save(email);
    }

    @Override
    public Optional<Email> findById(Long id) {
        return this.emailJpaRepository.findById(id);
    }
}
