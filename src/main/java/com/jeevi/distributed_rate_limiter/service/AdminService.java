package com.jeevi.distributed_rate_limiter.service;

import com.jeevi.distributed_rate_limiter.dto.AdminStatsResponse;
import com.jeevi.distributed_rate_limiter.repository.ApiRequestLogRepository;
import com.jeevi.distributed_rate_limiter.repository.BlockedRequestRepository;
import com.jeevi.distributed_rate_limiter.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;
    private final ApiRequestLogRepository requestRepository;
    private final BlockedRequestRepository blockedRepository;

    public AdminStatsResponse getStats() {

        long totalUsers =
                userRepository.count();

        long totalRequests =
                requestRepository.count();

        long blockedRequests =
                blockedRepository.count();

        return new AdminStatsResponse(
                totalUsers,
                totalRequests,
                blockedRequests
        );
    }
}