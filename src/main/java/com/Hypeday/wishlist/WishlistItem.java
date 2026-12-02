package com.Hypeday.wishlist;

import com.Hypeday.user.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.annotation.Priority;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "wishlist_items")
public class WishlistItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)  // many items -> one user
    @JoinColumn(name = "user_id")                        // the foreign key column
    @JsonIgnore                                          // don't print the whole user in JSON
    private User owner;

    @Column(nullable = false)
    private String title;           // "AirPods Pro"

    private String productUrl;      // Amazon/Flipkart link
    private String imageUrl;
    private Long priceInPaise;      // ₹2,499 is stored as 249900

    @Enumerated(EnumType.STRING)
    private Priority priority = Priority.LOW;   // enum: LOW, MEDIUM, HIGH

    private boolean reserved = false;   // a friend secretly said "I'll buy this"
    private Instant createdAt = Instant.now();

    public WishlistItem() {}

    public enum Priority { LOW, MEDIUM, HIGH }
}
