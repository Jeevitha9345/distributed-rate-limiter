package com.jeevi.distributed_rate_limiter.repository;

import com.jeevi.distributed_rate_limiter.entity.BlockedRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlockedRequestRepository
        extends JpaRepository<BlockedRequest, Long> {
}