package com.Hypeday.user;

import com.Hypeday.common.ApiException;
import com.Hypeday.user.dto.ContactSyncRequest;
import com.Hypeday.user.dto.UserDTO;
import com.Hypeday.user.entity.User;
import com.Hypeday.user.entity.UserContact;
import com.Hypeday.user.repository.UserContactRepository;
import com.Hypeday.user.repository.UserRepository;
import com.Hypeday.user.service.ContactService;
import com.Hypeday.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

import static java.lang.Long.valueOf;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final ContactService contactService;
    private final UserRepository userRepository;
    private  final UserContactRepository userContactRepository;

    public UserController(UserService userService, ContactService contactService, UserRepository userRepository, UserContactRepository userContactRepository) {
        this.userService = userService;
        this.contactService = contactService;
        this.userRepository = userRepository;
        this.userContactRepository = userContactRepository;
    }

    // CHANGED: "who am I?" - the app calls this when it opens
    @GetMapping("/me")
    public UserDTO.UserResponse me(@AuthenticationPrincipal Jwt jwt) {
        Long userId = Long.valueOf(jwt.getSubject());
        return userService.getProfile(userId);
    }

    // CHANGED: replaces POST /users - fill in or edit the profile
    @PatchMapping("/me")
    public UserDTO.UserResponse updateMe(@AuthenticationPrincipal Jwt jwt,
                                         @Valid @RequestBody UserDTO.UpdateProfileRequest req) {
        Long userId = Long.valueOf(jwt.getSubject());
        return userService.updateProfile(userId, req);
    }

    @PostMapping("/contacts/sync")
    public Map<String, Integer> sync(@AuthenticationPrincipal Jwt jwt,
                                     @Valid @RequestBody ContactSyncRequest request) {
        Long userId = Long.valueOf(jwt.getSubject());
        return Map.of("saved", contactService.sync(userId, request.phones()));
    }

    @GetMapping("/contacts/count")
    public Map<String, Long> countFriends(@AuthenticationPrincipal Jwt jwt) {
        Long userId = Long.valueOf(jwt.getSubject());
        User me = userRepository.findById(userId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));
        return Map.of("total", userContactRepository.countMutualFriends(userId, me.getPhone()));
    }
}