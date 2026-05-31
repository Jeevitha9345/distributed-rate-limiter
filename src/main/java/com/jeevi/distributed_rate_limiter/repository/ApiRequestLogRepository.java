package com.jeevi.distributed_rate_limiter.repository;

import com.jeevi.distributed_rate_limiter.entity.ApiRequestLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface ApiRequestLogRepository
        extends JpaRepository<ApiRequestLog, Long> {

    long countByUserEmailAndRequestTimeAfter(
            String userEmail,
            LocalDateTime time
    );
}