package com.Hypeday.friends;



import com.Hypeday.friends.entitiy.FriendRequest;
import com.Hypeday.friends.entitiy.Friendship;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FriendRequestRepository extends JpaRepository<FriendRequest, Long> {

    // used by send(): has A already sent B a request?
    boolean existsBySenderIdAndReceiverId(Long senderId, Long receiverId);

    // step 3: requests waiting for me (my inbox)
    List<FriendRequest> findByReceiverIdAndStatus(Long receiverId, FriendRequestStatus status);

    // step 3: requests I sent that are still pending
    List<FriendRequest> findBySenderIdAndStatus(Long senderId, FriendRequestStatus status);

    // step 3: load one request only if it belongs to me (for accept/reject)
    Optional<FriendRequest> findByIdAndReceiverId(Long id, Long receiverId);

    List<Friendship> findByUserOneIdOrUserTwoId(
            Long userOneId,
            Long userTwoId
    );

    boolean existsByUserOneIdAndUserTwoId(
            Long userOneId,
            Long userTwoId
    );
}


