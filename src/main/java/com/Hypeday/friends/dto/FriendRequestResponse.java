package com.Hypeday.friends.dto;

import com.Hypeday.friends.FriendRequest;
import com.Hypeday.friends.FriendRequestStatus;

import java.time.Instant;
import java.util.List;


public record FriendRequestResponse(
        Long id,
        Long senderId,
        String senderName,
        String senderUsername,
        String senderImage,
        Long receiverId,
        String receiverName,
        String status,
        Instant createdAt
) {

public static FriendRequestResponse from(FriendRequest request) {
    return new FriendRequestResponse(
            request.getId(),
            request.getSender().getId(),
            request.getSender().getName(),
            request.getSender().getUsername(),
            request.getSender().getAvatarUrl(),
            request.getReceiver().getId(),
            request.getReceiver().getName(),
            request.getStatus().name(),
            request.getCreatedAt()
    );
}
}