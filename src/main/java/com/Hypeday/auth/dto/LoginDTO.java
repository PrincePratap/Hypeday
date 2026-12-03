package com.Hypeday.auth.dto;

import jakarta.validation.constraints.NotBlank;

public class LoginDTO {

    public record LoginRequest(@NotBlank String phone, @NotBlank String otp) {}

    public record LoginResponse(String token, Long userId, boolean newUser) {}

    public record OtpRequest(@NotBlank String phone) {}

}
