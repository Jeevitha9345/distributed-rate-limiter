package com.jeevi.distributed_rate_limiter.controller;

import com.jeevi.distributed_rate_limiter.service.RateLimiterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RateLimiterController {

    private final RateLimiterService rateLimiterService;

    @GetMapping("/limited")
    public ResponseEntity<String> limitedApi(
            @RequestParam String email
    ) {

        boolean allowed =
                rateLimiterService.isAllowed(email);

        if(!allowed) {
            return ResponseEntity
                    .status(HttpStatus.TOO_MANY_REQUESTS)
                    .body("Rate Limit Exceeded");
        }

        return ResponseEntity.ok("Request Allowed");
    }
}