package com.Hypeday.auth;

import com.Hypeday.auth.dto.LoginDTO;
import jakarta.validation.Valid;
import lombok.extern.java.Log;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final OtpService otpService;
    private final AuthService authService;

    public AuthController(OtpService otpService, AuthService authService) {
        this.otpService = otpService;
        this.authService = authService;
    }

    @PostMapping("/otp/request")
    public Map<String, String> requestOtp(@Valid @RequestBody LoginDTO.OtpRequest req) {
        otpService.sendOtp(req.phone());
        return Map.of("message", "OTP sent");
    }

    @PostMapping("/otp/verify")   // CHANGED: lowercase, clearer name
    public LoginDTO.LoginResponse login(@Valid @RequestBody LoginDTO.LoginRequest req) {
        return authService.login(req);
    }

    @PostMapping("/setUser")
    public LoginDTO.LoginResponse setUser (@Valid @RequestBody LoginDTO.seUserRequest request){

        return
    }


}