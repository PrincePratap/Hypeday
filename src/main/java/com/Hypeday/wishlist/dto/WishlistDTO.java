package com.Hypeday.wishlist.dto;


import com.Hypeday.wishlist.entity.WishlistItem;
import com.Hypeday.wishlist.enums.Priority;
import com.Hypeday.wishlist.enums.Status;
import com.Hypeday.wishlist.enums.Visibility;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class WishlistDTO {

    // IN: add a new item
    public record CreateItemRequest(
            @NotBlank(message = "Title is required")
            @Size(max = 100) String title,

            @Size(max = 300) String description,
            String productUrl,
            String imageUrl,
            String category,

            @NotNull(message = "Price is required")
            @Positive(message = "Price must be more than 0")
            Long priceInPaise,                 // ₹2,499 -> 249900

            @Min(1) Integer quantity,          // null means 1
            Boolean groupGift,
            Priority priority,
            Visibility visibility,
            @FutureOrPresent LocalDate neededBy
    ) {}

    // IN: edit an item. Every field optional: null = "don't change it"
    public record UpdateItemRequest(
            @Size(max = 100) String title,
            @Size(max = 300) String description,
            String productUrl,
            String imageUrl,
            String category,
            @Positive Long priceInPaise,
            @Min(1) Integer quantity,
            Boolean groupGift,
            Priority priority,
            Visibility visibility,
            @FutureOrPresent LocalDate neededBy
    ) {}

    // OUT: what the OWNER sees. No reservedBy, so the surprise isn't spoiled.
    public record OwnerItemResponse(
            Long id, String title, String description, String productUrl,
            String imageUrl, String category, int quantity,
            long priceInPaise, long collectedInPaise, long remainingInPaise,
            boolean groupGift, Priority priority, Visibility visibility,
            LocalDate neededBy
    ) {
        public static OwnerItemResponse from(WishlistItem i) {
            return new OwnerItemResponse(
                    i.getId(), i.getTitle(), i.getDescription(), i.getProductUrl(),
                    i.getImageUrl(), i.getCategory(), i.getQuantity(),
                    i.getPriceInPaise(), i.getCollectedInPaise(), i.getRemainingInPaise(),
                    i.isGroupGift(), i.getPriority(), i.getVisibility(), i.getNeededBy());
        }
    }

    // OUT: what a FRIEND sees. Includes status and who reserved it.
    public record FriendItemResponse(
            Long id, String title, String description, String productUrl,
            String imageUrl, long priceInPaise, long collectedInPaise,
            long remainingInPaise, boolean groupGift, Priority priority,
            LocalDate neededBy, Status status,
            String reservedByName       // null if nobody reserved it
    ) {
        public static FriendItemResponse from(WishlistItem i) {
            return new FriendItemResponse(
                    i.getId(), i.getTitle(), i.getDescription(), i.getProductUrl(),
                    i.getImageUrl(), i.getPriceInPaise(), i.getCollectedInPaise(),
                    i.getRemainingInPaise(), i.isGroupGift(), i.getPriority(),
                    i.getNeededBy(), i.getStatus(),
                    i.getReservedBy() == null ? null : i.getReservedBy().getName());
        }
    }
}
