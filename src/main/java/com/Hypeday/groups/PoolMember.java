package com.Hypeday.groups;


import com.Hypeday.user.entity.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.Instant;

@Entity
@Table(name = "pool_members",
        uniqueConstraints = @UniqueConstraint(columnNames = {"pool_id", "user_id"}))
@Getter @Setter
public class PoolMember {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pool_id")
    private Pool pool;              // must be named "pool" (matches mappedBy)

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false)
    private long pledgedInPaise = 0;   // what they promised

    @Column(nullable = false)
    private long paidInPaise = 0;      // what they actually paid

    @Column(nullable = false, updatable = false)
    private Instant joinedAt = Instant.now();
}
