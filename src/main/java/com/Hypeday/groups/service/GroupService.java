package com.Hypeday.groups.service;

import com.Hypeday.common.ApiException;
import com.Hypeday.groups.dto.CreateGroupRequest;
import com.Hypeday.groups.dto.GroupResponse;
import com.Hypeday.groups.entity.Group;
import com.Hypeday.groups.enums.GroupRole;
import com.Hypeday.groups.repository.GroupRepository;
import com.Hypeday.user.entity.User;
import com.Hypeday.user.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class GroupService {

    private final GroupRepository groups;
    private final UserRepository userRepository;


    public GroupService(GroupRepository groups, UserRepository users, UserRepository userRepository) {
        this.groups = groups;
        this.userRepository = userRepository;
    }

    // @Transactional: the group and all member rows are saved together,
    // or nothing is saved if anything fails.
    @Transactional
    public GroupResponse createGroup(Long userId , CreateGroupRequest req) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));
        Group group = new Group(req.groupName(), req.tagline(),req.type(),req.icon());
        group.setAdminId(userId);
        group.setAdminName(user.getName());
        group.setCreatedAt(Instant.now());
        return GroupResponse.from(groups.save(group));
    }

    private static String blankToNull(String s) {
        return (s == null || s.isBlank()) ? null : s.trim();
    }
}
