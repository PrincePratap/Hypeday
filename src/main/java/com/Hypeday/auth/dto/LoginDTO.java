package com.Hypeday.auth.dto;

import com.Hypeday.user.entity.User;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public class LoginDTO {

    public record LoginRequest(@NotBlank String phone, @NotBlank String otp) {
    }

    public  record seUserRequest(
            @NotBlank
            String name,
            @NotBlank
            String username,
            String gender,
            String avatarUrl,
            String email,
            String bio,
            LocalDate birthday,
            Boolean showBirthYear
    ){

    }

    public record LoginResponse(
            String token,
            Long userId,
            String username,
            String name,
            String phone,
            String avatarUrl,
            String email,
            String bio,
            LocalDate birthday,
            boolean profileCompleted) {

        public static LoginResponse from(User u, String token) {
            return new LoginResponse(
                    token, u.getId(),
                    u.getUsername(),
                    u.getName(),
                    u.getPhone(),
                    u.getAvatarUrl(),
                    u.getEmail(),
                    u.getBio(),
                    u.getBirthday(),
                    u.isProfileCompleted()
            );
        }
    }

    public record OtpRequest(@NotBlank String countyCode, @NotBlank String phone) {

    }

}
