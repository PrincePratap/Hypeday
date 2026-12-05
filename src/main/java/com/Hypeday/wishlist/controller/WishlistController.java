package com.Hypeday.wishlist.controller;


import com.Hypeday.common.ApiException;
import com.Hypeday.user.repository.UserRepository;
import com.Hypeday.wishlist.WishlistItemRepository;
import com.Hypeday.wishlist.dto.WishlistDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import com.Hypeday.wishlist.entity.WishlistItem;
import lombok.RequiredArgsConstructor;
import java.util.List;

@RestController
@RequestMapping("/api/v1/wishlist")
@RequiredArgsConstructor
public class WishlistController {

    private final WishlistItemRepository wishlistItemRepository;
    private final UserRepository userRepository;

    @GetMapping
    public List<WishlistDTO.OwnerItemResponse> getMyWishlist(@AuthenticationPrincipal Jwt jwt) {
        Long  userId = Long.valueOf(jwt.getSubject());
        return wishlistItemRepository.findByOwnerIdOrderByCreatedAtDesc(userId)
                .stream().map(WishlistDTO.OwnerItemResponse::from).toList();
    }

    @GetMapping("/{itemId}")
    public WishlistDTO.OwnerItemResponse getItem(@AuthenticationPrincipal Jwt jwt,
                                                 @PathVariable Long itemId) {
        Long userId = Long.valueOf(jwt.getSubject());
        return wishlistItemRepository.findByIdAndOwnerId(itemId, userId)
                .map(WishlistDTO.OwnerItemResponse::from)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Item not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WishlistDTO.OwnerItemResponse createItem(@AuthenticationPrincipal Jwt jwt,
                                                    @Valid @RequestBody WishlistDTO.CreateItemRequest request) {
        Long userId = Long.valueOf(jwt.getSubject());
        if (wishlistItemRepository.countByOwnerId(userId) >= 50) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Wishlist can have max 50 items");
        }

        WishlistItem item = new WishlistItem();
        item.setOwner(userRepository.getReferenceById(userId));
        item.setTitle(request.title().trim());
        item.setDescription(request.description());
        item.setProductUrl(request.productUrl());
        item.setImageUrl(request.imageUrl());
        item.setCategory(request.category());
        item.setPriceInPaise(request.priceInPaise());
        if (request.quantity() != null)   item.setQuantity(request.quantity());
        if (request.groupGift() != null)  item.setGroupGift(request.groupGift());
        if (request.priority() != null)   item.setPriority(request.priority());
        if (request.visibility() != null) item.setVisibility(request.visibility());
        item.setNeededBy(request.neededBy());

        return WishlistDTO.OwnerItemResponse.from(wishlistItemRepository.save(item));
    }
}