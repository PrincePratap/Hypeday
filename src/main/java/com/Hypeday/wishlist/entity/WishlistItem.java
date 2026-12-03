package com.Hypeday.wishlist.entity;

import com.Hypeday.user.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "wishlist_items")
public class WishlistItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User owner;

    // --- the item ---
    @Column(nullable = false)
    private String title;              // "AirPods Pro"
    private String description;        // "white, 2nd gen"
    private String productUrl;
    private String imageUrl;
    private String category;           // "Tech", "Books", "Fashion"
    private int quantity = 1;

    // --- money (all in paise) ---
    @Column(nullable = false)
    private Long priceInPaise;                 // ₹2,499 = 249900
    private Long collectedInPaise = 0L;        // how much friends have paid so far
    private boolean groupGift = false;         // can many friends chip in?

    // --- rules ---
    @Enumerated(EnumType.STRING)
    private Priority priority = Priority.MEDIUM;

    @Enumerated(EnumType.STRING)
    private Visibility visibility = Visibility.FRIENDS;   // who can see it

    private LocalDate neededBy;        // last date, usually the birthday

    // --- status ---
    @Enumerated(EnumType.STRING)
    private Status status = Status.OPEN;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reserved_by_id")
    @JsonIgnore
    private User reservedBy;           // the friend who said "I'll buy it" (hidden from owner)

    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();

    public WishlistItem() {}

    // calculated, not stored
    public long getRemainingInPaise() {
        return priceInPaise - collectedInPaise;
    }


    // getters and setters
}