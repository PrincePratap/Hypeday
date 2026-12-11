package com.Hypeday.groups.dto;

import com.Hypeday.groups.entity.Group;
import com.Hypeday.groups.enums.GroupRole;
import com.Hypeday.groups.enums.GroupType;

import java.util.List;

public record GroupResponse(
        Long groupId,
        String adminName,
        String name,
        String tagline,
        GroupType type,
        String icon
) {
    public static GroupResponse from(Group g) {


        return new GroupResponse(
                g.getId(),
                g.getAdminName(),
                g.getGroupName(),
                g.getTagline(),
                g.getType(),
                g.getIcon()
        );
    }
}