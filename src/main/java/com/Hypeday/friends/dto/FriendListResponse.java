package com.Hypeday.friends.dto;


import java.util.List;

public record FriendListResponse(
        String message,
        int count,
        List<FriendResponse> friends
) {}