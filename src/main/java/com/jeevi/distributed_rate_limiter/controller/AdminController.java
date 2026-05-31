package com.jeevi.distributed_rate_limiter.controller;

import com.jeevi.distributed_rate_limiter.dto.AdminStatsResponse;
import com.jeevi.distributed_rate_limiter.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/admin/stats")
    public AdminStatsResponse getStats() {

        return adminService.getStats();
    }
}