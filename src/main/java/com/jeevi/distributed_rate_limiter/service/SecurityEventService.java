package com.jeevi.distributed_rate_limiter.service;

import com.jeevi.distributed_rate_limiter.entity.SecurityEvent;
import com.jeevi.distributed_rate_limiter.repository.SecurityEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SecurityEventService {

    private final SecurityEventRepository repository;

    public void logEvent(
            String eventType,
            String email
    ) {

        repository.save(
                SecurityEvent.builder()
                        .eventType(eventType)
                        .userEmail(email)
                        .eventTime(LocalDateTime.now())
                        .build()
        );
    }
}