package com.Hypeday.friends;

import com.Hypeday.common.ApiException;
import com.Hypeday.friends.dto.FriendRequestListResponse;
import com.Hypeday.friends.dto.FriendRequestResponse;
import com.Hypeday.user.entity.User;
import com.Hypeday.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FriendRequestService {
    private final FriendRequestRepository requestRepo;
    private final UserRepository userRepo;

    @Transactional
    public FriendRequestResponse send(Long senderId, Long receiverId) {
        if (senderId.equals(receiverId))
            throw new ApiException(HttpStatus.BAD_REQUEST, "You can't send a request to yourself");

        User receiver = userRepo.findById(receiverId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));

        if (requestRepo.existsBySenderIdAndReceiverId(senderId, receiverId))
            throw new ApiException(HttpStatus.CONFLICT, "Request already sent");

        if (requestRepo.existsBySenderIdAndReceiverId(receiverId, senderId))
            throw new ApiException(HttpStatus.CONFLICT, "They already sent you a request. Accept it instead");

        FriendRequest req = new FriendRequest();
        req.setSender(userRepo.getReferenceById(senderId));
        req.setReceiver(receiver);
        return FriendRequestResponse.from(requestRepo.save(req));
    }

    @Transactional(readOnly = true)
    public FriendRequestListResponse incoming(Long userId) {

        List<FriendRequestResponse> requests = requestRepo
                .findByReceiverIdAndStatus(userId, FriendRequestStatus.PENDING)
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
}