package com.Hypeday.auth.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

public class SearchDTO {

    public record SearchRequest(@NotBlank String phone, @NotBlank String otp) {
    }
    public record UserResult( String avatarUrl, @NotBlank String Name, @NotBlank String username , Long userID) {

    }

    public record SearchResponse(
            String message,
            int count,
            List<UserResult> users
    ) {}

    }
