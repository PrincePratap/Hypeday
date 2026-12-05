package com.Hypeday.user.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record ContactSyncRequest(
        @NotNull @Size(max = 5000) List<String> phones
) {}
