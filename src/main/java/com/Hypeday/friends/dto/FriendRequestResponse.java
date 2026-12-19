package com.Hypeday.friends.dto;

import com.Hypeday.friends.FriendRequest;
import com.Hypeday.friends.FriendRequestStatus;

import java.time.Instant;

public record FriendRequestResponse(
        Long id, Long senderId, String senderName,
        Long receiverId, String receiverName,
        FriendRequestStatus status, Instant createdAt) {

    public static FriendRequestResponse from(FriendRequest r) {
        return new FriendRequestResponse(r.getId(),
                r.getSender().getId(), r.getSender().getName(),
                r.getReceiver().getId(), r.getReceiver().getName(),
                r.getStatus(), r.getCreatedAt());
    }
}