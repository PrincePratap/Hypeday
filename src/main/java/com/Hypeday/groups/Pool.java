package com.Hypeday.groups;   // NEW: moved to entity folder

import com.Hypeday.groups.enums.PoolStatus;
import com.Hypeday.groups.enums.PoolType;
import com.Hypeday.user.entity.User;
import com.Hypeday.wishlist.entity.WishlistItem;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;               // NEW

@Entity
@Table(name = "pools")
@Getter @Setter
public class Pool {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PoolType type;

    @Column(nullable = false)
    private long targetInPaise;

    @Column(nullable = false)
    private long collectedInPaise = 0;

    private LocalDate deadline;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PoolStatus status = PoolStatus.OPEN;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "organizer_id")
    private User organizer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id")
    private WishlistItem item;

    @OneToMany(mappedBy = "pool", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PoolMember> members = new ArrayList<>();

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    // NEW: always add members through this
    public void addMember(PoolMember member) {
        members.add(member);
        member.setPool(this);
    }
}