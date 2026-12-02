package com.Hypeday.auth;


import com.Hypeday.common.ApiException;
import com.Hypeday.user.User;
import com.Hypeday.user.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class AuthService {

    private final OtpService otpService;
    private final UserRepository userRepository;

    public AuthService(OtpService otpService, UserRepository userRepository) {
        this.otpService = otpService;
        this.userRepository = userRepository;
    }

    public User login(String phone, String otp) {
        // 1. check the code
        if (!otpService.verifyOtp(phone, otp)) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Invalid or expired OTP");
        }

        // 2. find the user, or create a new one
        User user = userRepository.findByPhone(phone)
                .orElseGet(() -> userRepository.save(new User(phone)));

        // 3. remember when they last logged in
        user.setLastLoginAt(Instant.now());
        return userRepository.save(user);
    }
}