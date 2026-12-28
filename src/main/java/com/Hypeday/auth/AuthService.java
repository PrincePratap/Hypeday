package com.Hypeday.auth;

import com.Hypeday.auth.dto.LoginDTO;
import com.Hypeday.auth.jwt.JwtService;
import com.Hypeday.common.ApiException;
import com.Hypeday.user.entity.User;
import com.Hypeday.user.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;

@Service
public class AuthService {

    private final OtpService otpService;
    private final UserRepository userRepository;
    private final JwtService jwtService;   // CHANGED: final

    // CHANGED: JwtService added, so Spring passes it in
    public AuthService(OtpService otpService, UserRepository userRepository, JwtService jwtService) {
        this.otpService = otpService;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public LoginDTO.LoginResponse login(LoginDTO.LoginRequest request) {
        // CHANGED: check the OTP first. Wrong code means no token.
        if (!otpService.verifyOtp(request.phone(), request.otp())) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Invalid or expired OTP");
        }

        Optional<User> existing = userRepository.findByPhone(request.phone());
        boolean newUser = existing.isEmpty();

        User user = existing.orElseGet(() -> new User(request.phone()));   // CHANGED: no double save
        user.setLastLoginAt(Instant.now());
        User saved = userRepository.save(user);

     // one save does both create and update
        LoginDTO.LoginResponse response  = LoginDTO.LoginResponse.from(user, jwtService.createToken(saved));
        System.out.println("Login request : "+ request );
        System.out.println("Login response : "+ response );

        return response;
    }
}