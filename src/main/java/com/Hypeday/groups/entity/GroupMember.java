package com.Hypeday.groups.entity;

import com.Hypeday.groups.enums.GroupRole;
import com.Hypeday.user.entity.User;
import jakarta.persistence.*;

import java.time.Instant;

// Join table between users and groups. The role lives here, because a user
// can be admin of one group and an ordinary member of another.
@Entity
@Table(name = "group_members",
        uniqueConstraints = @UniqueConstraint(columnNames = {"group_id", "user_id"}))
public class GroupMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "group_id")
    private Group group;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private GroupRole role;

    @Column(nullable = false, updatable = false)
    private Instant joinedAt = Instant.now();

    protected GroupMember() {}

    GroupMember(Group group, User user, GroupRole role) {
        this.group = group;
        this.user = user;
        this.role = role;
    }

    public User getUser() { return user; }
    public GroupRole getRole() { return role; }
}
