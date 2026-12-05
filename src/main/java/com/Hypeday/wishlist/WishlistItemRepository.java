package com.Hypeday.wishlist;

import com.Hypeday.wishlist.entity.WishlistItem;
import com.Hypeday.wishlist.enums.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WishlistItemRepository extends JpaRepository<WishlistItem, Long> {

    List<WishlistItem> findByOwnerIdOrderByCreatedAtDesc(Long ownerId);

    Page<WishlistItem> findByOwnerId(Long ownerId, Pageable pageable);

    Optional<WishlistItem> findByIdAndOwnerId(Long id, Long ownerId);

    List<WishlistItem> findByOwnerIdAndStatus(Long ownerId, Status status);

    List<WishlistItem> findByOwnerIdAndTitleContainingIgnoreCase(Long ownerId, String keyword);

    long countByOwnerId(Long ownerId);

    boolean existsByOwnerIdAndTitleIgnoreCase(Long ownerId, String title);

    @Transactional
    long deleteByIdAndOwnerId(Long id, Long ownerId);
}