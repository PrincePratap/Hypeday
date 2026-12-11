package com.Hypeday.groups.controller;

import com.Hypeday.groups.dto.CreateGroupRequest;
import com.Hypeday.groups.dto.GroupResponse;
import com.Hypeday.groups.service.GroupService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;


@RestController
@RequestMapping("/api/groups")
public class GroupController {

    private final GroupService service;

    public GroupController(GroupService service) {
        this.service = service;
    }

    // POST /api/groups -> 201 Created, Location: /api/groups/{id}
    // Principal comes from your JWT filter; getName() is the username.
    @PostMapping
    public GroupResponse create(@Valid @RequestBody CreateGroupRequest req, Jwt jwt ) {
        Long userId = Long.valueOf(jwt.getSubject());
        service.createGroup(userId, req);
        return   service.createGroup(userId,req);
    }
}