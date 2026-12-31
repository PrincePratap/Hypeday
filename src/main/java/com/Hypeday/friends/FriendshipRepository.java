package com.Hypeday.friends;

import com.Hypeday.friends.entitiy.Friendship;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FriendshipRepository
        extends JpaRepository<Friendship, Long> {

    List<Friendship> findByUserOneIdOrUserTwoId(
            Long userOneId,
            Long userTwoId
    );

    boolean existsByUserOneIdAndUserTwoId(
            Long userOneId,
            Long userTwoId
    );
}