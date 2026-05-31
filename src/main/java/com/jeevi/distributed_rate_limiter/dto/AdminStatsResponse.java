package com.jeevi.distributed_rate_limiter.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AdminStatsResponse {

    private long totalUsers;
    private long totalRequests;
    private long blockedRequests;
}