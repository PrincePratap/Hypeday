package com.Hypeday.auth;

import com.Hypeday.auth.dto.LoginDTO;
import com.Hypeday.auth.dto.SearchDTO;
import com.Hypeday.auth.jwt.JwtService;
import com.Hypeday.common.ApiException;
import com.Hypeday.user.entity.User;
import com.Hypeday.user.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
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

        // Step 1: Verify OTP
        if (!otpService.verifyOtp(request.phone(), request.otp())) {
            throw new ApiException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid or expired OTP"
            );
        }

        // Step 2: Find existing user
        Optional<User> existing =
                userRepository.findByPhone(request.phone());

        // Step 3: Create new user if not found
        User user = existing.orElseGet(
                () -> new User(request.phone())
        );

        // Step 4: Check profile completion
        boolean isProfileIncomplete =
                user.getName() == null || user.getName().isBlank()
                        || user.getUsername() == null || user.getUsername().isBlank()
                        || user.getBirthday() == null
                        || user.getGender() == null || user.getGender().toString().isBlank();

        user.setProfileCompleted(!isProfileIncomplete);

        // Step 5: Update last login
        user.setLastLoginAt(Instant.now());

        // Step 6: Save user
        User saved = userRepository.save(user);

        // Step 7: Generate JWT and response
        LoginDTO.LoginResponse response =
                LoginDTO.LoginResponse.from(
                        saved,
                        jwtService.createToken(saved)
                );

        System.out.println("Login request received for phone: " + request.phone());
        System.out.println("Profile completed: " + saved);

        return response;
    }

    public  LoginDTO.LoginResponse setUser(Long userId, LoginDTO.seUserRequest req){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,"User not found "));

        user.setName(req.name());
        user.setUsername(req.username());
        if (req.showBirthYear() != null) {          // only change it if the app sent it
            user.setShowBirthYear(req.showBirthYear());
        }
        user.setGender(req.gender());
        user.setAvatarUrl(req.avatarUrl());
        user.setEmail(req.email());
        user.setBio(req.bio());
        user.setBirthday(req.birthday());
        user.setProfileCompleted(true);
        user.setUpdatedAt(Instant.now());

        User saved  = userRepository.save(user);


        LoginDTO.LoginResponse response =
                LoginDTO.LoginResponse.from(
                        saved,
                        jwtService.createToken(saved)
                );

        return  response;
    }

    public SearchDTO.SearchResponse searchUser(String nameOrUsername) {

        if (nameOrUsername == null || nameOrUsername.isBlank()) {
            throw new ApiException(
                    HttpStatus.BAD_REQUEST,
                    "Search query cannot be empty"
            );
        }

        List<SearchDTO.UserResult> users =
                userRepository.findByNameOrUsername(nameOrUsername.trim())
                        .stream()
                        .map(user -> new SearchDTO.UserResult(
                                user.getAvatarUrl(),
                                user.getName(),
                                user.getUsername(),
                                user.getId()
                        ))
                        .toList();

        String message = users.isEmpty()
                ? "No users found"
                : "Users found successfully";

        return new SearchDTO.SearchResponse(
                message,
                users.size(),
                users
        );
    }



}