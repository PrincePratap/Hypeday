package com.Hypeday.friends.dto;

import java.util.List;

public record FriendRequestListResponse(
        String message,
        int count,
        List<FriendRequestResponse> requests
) {}
