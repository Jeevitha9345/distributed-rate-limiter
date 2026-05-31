package com.jeevi.distributed_rate_limiter.service;

import com.jeevi.distributed_rate_limiter.entity.ApiRequestLog;
import com.jeevi.distributed_rate_limiter.entity.BlockedRequest;
import com.jeevi.distributed_rate_limiter.repository.ApiRequestLogRepository;
import com.jeevi.distributed_rate_limiter.repository.BlockedRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class RateLimiterService {

    private final ApiRequestLogRepository repository;
    private final BlockedRequestRepository blockedRepository;
    private final SecurityEventService securityEventService;

    private static final int LIMIT = 5;

    public boolean isAllowed(String email) {

        LocalDateTime oneMinuteAgo =
                LocalDateTime.now().minusMinutes(1);

        long requestCount =
                repository.countByUserEmailAndRequestTimeAfter(
                        email,
                        oneMinuteAgo
                );

        if (requestCount >= LIMIT) {

            blockedRepository.save(
                    BlockedRequest.builder()
                            .userEmail(email)
                            .reason("Rate Limit Exceeded")
                            .blockedAt(LocalDateTime.now())
                            .build()
            );

            securityEventService.logEvent(
                    "RATE_LIMIT_EXCEEDED",
                    email
            );

            return false;
        }

        repository.save(
                ApiRequestLog.builder()
                        .userEmail(email)
                        .requestTime(LocalDateTime.now())
                        .build()
        );

        return true;
    }
}