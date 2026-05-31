package com.jeevi.distributed_rate_limiter.dto;

import lombok.Data;

@Data
public class LoginRequest {

    private String email;
    private String password;
}