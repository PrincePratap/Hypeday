package com.Hypeday.wishlist.entity;

import com.Hypeday.user.entity.User;
import com.Hypeday.wishlist.enums.Priority;
import com.Hypeday.wishlist.enums.Status;
import com.Hypeday.wishlist.enums.Visibility;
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

    public Long getCollectedInPaise() {
        return collectedInPaise;
    }

    public void setCollectedInPaise(Long collectedInPaise) {
        this.collectedInPaise = collectedInPaise;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getProductUrl() {
        return productUrl;
    }

    public void setProductUrl(String productUrl) {
        this.productUrl = productUrl;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Long getPriceInPaise() {
        return priceInPaise;
    }

    public void setPriceInPaise(Long priceInPaise) {
        this.priceInPaise = priceInPaise;
    }

    public boolean isGroupGift() {
        return groupGift;
    }

    public void setGroupGift(boolean groupGift) {
        this.groupGift = groupGift;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public Visibility getVisibility() {
        return visibility;
    }

    public void setVisibility(Visibility visibility) {
        this.visibility = visibility;
    }

    public LocalDate getNeededBy() {
        return neededBy;
    }

    public void setNeededBy(LocalDate neededBy) {
        this.neededBy = neededBy;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public User getReservedBy() {
        return reservedBy;
    }

    public void setReservedBy(User reservedBy) {
        this.reservedBy = reservedBy;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();

    public WishlistItem() {}

    // calculated, not stored
    public long getRemainingInPaise() {
        return priceInPaise - collectedInPaise;
    }


    // getters and setters
}