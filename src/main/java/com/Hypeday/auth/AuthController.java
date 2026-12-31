package com.Hypeday.auth;

import com.Hypeday.auth.dto.LoginDTO;
import com.Hypeday.auth.dto.SearchDTO;
import com.Hypeday.user.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.extern.java.Log;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final OtpService otpService;
    private final AuthService authService;
    private  final UserRepository userRepository;

    public AuthController(OtpService otpService, AuthService authService, UserRepository userRepository) {
        this.otpService = otpService;
        this.authService = authService;
        this.userRepository = userRepository;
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

    @PatchMapping("/setUser")
    public LoginDTO.LoginResponse setUser (@AuthenticationPrincipal Jwt jwt,@Valid @RequestBody LoginDTO.seUserRequest request){
        Long userId = Long.valueOf(jwt.getSubject());
        return authService.setUser(userId,request);
    }

    @GetMapping("/existsByUsername")
    public boolean existsByUsername(String username){
        return userRepository.existsByUsername(username);
    }

    @GetMapping("/search")
    public List<SearchDTO.SearchResponse> searchUser(
            @AuthenticationPrincipal Jwt jwt,
            @RequestParam String nameOrUsername
    ) {
        return authService.searchUser(nameOrUsername);
    }


}