
package com.Hypeday.friends;

import com.Hypeday.friends.dto.FriendListResponse;
import com.Hypeday.friends.dto.FriendRequestListResponse;
import com.Hypeday.friends.dto.FriendRequestResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/friends")
@RequiredArgsConstructor
public class FriendRequestController {

    private final FriendRequestService service;

    @PostMapping("/send")
    @ResponseStatus(HttpStatus.CREATED)
    public FriendRequestResponse send(
            @AuthenticationPrincipal Jwt jwt,
            @RequestParam Long receiverId) {

        Long userId = Long.valueOf(jwt.getSubject());
        return service.send(userId, receiverId);
    }

    @GetMapping("/received")
    public FriendRequestListResponse incoming(
            @AuthenticationPrincipal Jwt jwt) {

        Long userId = Long.valueOf(jwt.getSubject());
        return service.incoming(userId);
    }

    @PatchMapping("/{requestId}/accept")
    public FriendRequestResponse accept(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable Long requestId) {

        Long userId = Long.valueOf(jwt.getSubject());
        return service.accept(requestId, userId);
    }

    @PatchMapping("/{requestId}/reject")
    public FriendRequestResponse reject(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable Long requestId) {

        Long userId = Long.valueOf(jwt.getSubject());
        return service.reject(requestId, userId);
    }

    @GetMapping
    public FriendListResponse getFriends(
            @AuthenticationPrincipal Jwt jwt) {

        Long userId = Long.valueOf(jwt.getSubject());

        return service.getFriends(userId);
    }
}
