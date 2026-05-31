package com.jeevi.distributed_rate_limiter.service;

import com.jeevi.distributed_rate_limiter.dto.LoginRequest;
import com.jeevi.distributed_rate_limiter.dto.LoginResponse;
import com.jeevi.distributed_rate_limiter.dto.RegisterRequest;
import com.jeevi.distributed_rate_limiter.entity.User;
import com.jeevi.distributed_rate_limiter.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final SecurityEventService securityEventService;
    private final BCryptPasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public String register(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return "Email already exists";
        }

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        userRepository.save(user);
        securityEventService.logEvent(
                "USER_REGISTERED",
                user.getEmail()
        );
        return "User Registered Successfully";
    }

    public LoginResponse login(LoginRequest request) {

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElse(null);

        if(user == null) {

            securityEventService.logEvent(
                    "LOGIN_FAILED",
                    request.getEmail()
            );

            throw new RuntimeException("User Not Found");
        }

        boolean matches = passwordEncoder.matches(
                request.getPassword(),
                user.getPassword());

        if(!matches) {

            securityEventService.logEvent(
                    "LOGIN_FAILED",
                    request.getEmail()
            );

            throw new RuntimeException("Invalid Password");
        }

        securityEventService.logEvent(
                "LOGIN_SUCCESS",
                user.getEmail()
        );

        String token = jwtService.generateToken(
                user.getEmail());

        return new LoginResponse(token);
    }
}