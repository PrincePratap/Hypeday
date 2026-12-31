
package com.Hypeday.friends;

import com.Hypeday.common.ApiException;
import com.Hypeday.friends.dto.FriendListResponse;
import com.Hypeday.friends.dto.FriendRequestListResponse;
import com.Hypeday.friends.dto.FriendRequestResponse;
import com.Hypeday.friends.dto.FriendResponse;
import com.Hypeday.friends.entitiy.FriendRequest;
import com.Hypeday.friends.entitiy.Friendship;
import com.Hypeday.user.entity.User;
import com.Hypeday.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FriendRequestService {

    private final FriendshipRepository friendshipRepo;
    private final FriendRequestRepository requestRepo;
    private final UserRepository userRepo;

    @Transactional
    public FriendRequestResponse send(Long senderId, Long receiverId) {

        if (senderId.equals(receiverId)) {
            throw new ApiException(
                    HttpStatus.BAD_REQUEST,
                    "You can't send a request to yourself"
            );
        }

        User sender = userRepo.findById(senderId)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND, "Sender not found"
                ));

        User receiver = userRepo.findById(receiverId)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND, "Receiver not found"
                ));

        Long userOneId = Math.min(senderId, receiverId);
        Long userTwoId = Math.max(senderId, receiverId);

        if (friendshipRepo.existsByUserOneIdAndUserTwoId(
                userOneId, userTwoId)) {
            throw new ApiException(
                    HttpStatus.CONFLICT,
                    "You are already friends"
            );
        }

        if (requestRepo.existsBySenderIdAndReceiverId(senderId, receiverId)) {
            throw new ApiException(
                    HttpStatus.CONFLICT,
                    "Request already sent"
            );
        }

        if (requestRepo.existsBySenderIdAndReceiverId(receiverId, senderId)) {
            throw new ApiException(
                    HttpStatus.CONFLICT,
                    "They already sent you a request. Accept it instead"
            );
        }

        FriendRequest request = new FriendRequest();
        request.setSender(sender);
        request.setReceiver(receiver);

        return FriendRequestResponse.from(requestRepo.save(request));
    }

    @Transactional(readOnly = true)
    public FriendRequestListResponse incoming(Long userId) {

        List<FriendRequestResponse> requests = requestRepo
                .findByReceiverIdAndStatus(
                        userId, FriendRequestStatus.PENDING
                )
                .stream()
                .map(FriendRequestResponse::from)
                .toList();

        String message = requests.isEmpty()
                ? "No friend requests found"
                : "Friend requests fetched successfully";

        return new FriendRequestListResponse(
                message,
                requests.size(),
                requests
        );
    }

    @Transactional
    public FriendRequestResponse accept(Long requestId, Long userId) {

        FriendRequest request = findPendingRequest(requestId, userId);

        Long senderId = request.getSender().getId();
        Long receiverId = request.getReceiver().getId();

        Long userOneId = Math.min(senderId, receiverId);
        Long userTwoId = Math.max(senderId, receiverId);

        if (!friendshipRepo.existsByUserOneIdAndUserTwoId(
                userOneId, userTwoId)) {

            Friendship friendship = new Friendship();
            friendship.setUserOne(userRepo.getReferenceById(userOneId));
            friendship.setUserTwo(userRepo.getReferenceById(userTwoId));

            friendshipRepo.save(friendship);
        }

        request.setStatus(FriendRequestStatus.ACCEPTED);
        request.setRespondedAt(Instant.now());

        return FriendRequestResponse.from(request);
    }

    @Transactional
    public FriendRequestResponse reject(Long requestId, Long userId) {

        FriendRequest request = findPendingRequest(requestId, userId);

        request.setStatus(FriendRequestStatus.REJECTED);
        request.setRespondedAt(Instant.now());

        return FriendRequestResponse.from(request);
    }

    private FriendRequest findPendingRequest(Long requestId, Long userId) {

        FriendRequest request = requestRepo
                .findByIdAndReceiverId(requestId, userId)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND,
                        "Friend request not found"
                ));

        if (request.getStatus() != FriendRequestStatus.PENDING) {
            throw new ApiException(
                    HttpStatus.BAD_REQUEST,
                    "Friend request has already been processed"
            );
        }

        return request;
    }

    @Transactional(readOnly = true)
    public FriendListResponse getFriends(Long userId) {

        List<FriendResponse> friends = friendshipRepo
                .findByUserOneIdOrUserTwoId(userId, userId)
                .stream()
                .map(friendship -> {

                    User friend = friendship.getUserOne().getId().equals(userId)
                            ? friendship.getUserTwo()
                            : friendship.getUserOne();

                    return new FriendResponse(
                            friend.getId(),
                            friend.getName(),
                            friend.getUsername(),
                            friend.getAvatarUrl()
                    );
                })
                .toList();

        String message = friends.isEmpty()
                ? "No friends found"
                : "Friends fetched successfully";

        return new FriendListResponse(
                message,
                friends.size(),
                friends
        );
    }
}
