package com.Hypeday.friends;

import com.Hypeday.friends.dto.FriendRequestResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/friends/requests")
@RequiredArgsConstructor
public class FriendRequestController {
    private final FriendRequestService service;

    @PostMapping("/{receiverId}")
    @ResponseStatus(HttpStatus.CREATED)
    public FriendRequestResponse send(@AuthenticationPrincipal Long userId,
                                      @PathVariable Long receiverId) {
        return service.send(userId, receiverId);
    }

    @GetMapping("/incoming")
    public List<FriendRequestResponse> incoming(@AuthenticationPrincipal Long userId) {
        return service.incoming(userId);
    }
}
