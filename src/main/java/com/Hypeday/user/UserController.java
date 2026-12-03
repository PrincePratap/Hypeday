package com.Hypeday.user;

import com.Hypeday.user.dto.UserDTO;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // CHANGED: "who am I?" - the app calls this when it opens
    @GetMapping("/me")
    public UserDTO.UserResponse me(@AuthenticationPrincipal Jwt jwt) {
        Long userId = Long.valueOf(jwt.getSubject());   // id from the token
        return userService.getProfile(userId);
    }

    // CHANGED: replaces POST /users - fill in or edit the profile
    @PatchMapping("/me")
    public UserDTO.UserResponse updateMe(@AuthenticationPrincipal Jwt jwt,
                                         @Valid @RequestBody UserDTO.UpdateProfileRequest req) {
        Long userId = Long.valueOf(jwt.getSubject());
        return userService.updateProfile(userId, req);
    }
}