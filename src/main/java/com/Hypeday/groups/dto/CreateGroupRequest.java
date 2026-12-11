package com.Hypeday.groups.dto;

import com.Hypeday.groups.enums.GroupType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record CreateGroupRequest(
        @NotBlank @Size(max = 40) String groupName,
        @Size(max = 80) String tagline,
        @NotNull GroupType type,
        @Size(max = 30) String icon,
        @Size(max = 49) List<@NotBlank String> memberUsernames // + creator = 50 max
) {

}