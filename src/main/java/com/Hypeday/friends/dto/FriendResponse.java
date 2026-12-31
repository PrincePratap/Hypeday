package com.Hypeday.friends.dto;


public record FriendResponse(
        Long userId,
        String name,
        String username,
        String avatarUrl
) {}