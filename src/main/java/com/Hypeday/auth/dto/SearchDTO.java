package com.Hypeday.auth.dto;

import jakarta.validation.constraints.NotBlank;

public class SearchDTO {

    public record SearchRequest(@NotBlank String phone, @NotBlank String otp) {
    }
    public record SearchResponse( String avatarUrl, @NotBlank String Name, @NotBlank String username , Long userID) {

    }

    }
