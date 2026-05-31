package com.jeevi.distributed_rate_limiter.repository;

import com.jeevi.distributed_rate_limiter.entity.SecurityEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SecurityEventRepository
        extends JpaRepository<SecurityEvent, Long> {
}