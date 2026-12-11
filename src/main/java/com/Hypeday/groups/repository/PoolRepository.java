package com.Hypeday.groups.repository;

import com.Hypeday.groups.Pool;
import com.Hypeday.groups.enums.PoolStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;   // ✅ Spring's, not lettuce
import java.util.List;

public interface PoolRepository extends JpaRepository<Pool, Long> {

    // pools I created
    List<Pool> findByOrganizerIdOrderByCreatedAtDesc(Long organizerId);

    // pools I'm in (as organizer or member)
    @Query("""
        SELECT p FROM Pool p
        JOIN p.members m
        WHERE m.user.id = :userId
        ORDER BY p.createdAt DESC
        """)
    List<Pool> findPoolsOfUser(@Param("userId") Long userId);

    // open gift pools for one wishlist item
    List<Pool> findByItemIdAndStatus(Long itemId, PoolStatus status);
}
