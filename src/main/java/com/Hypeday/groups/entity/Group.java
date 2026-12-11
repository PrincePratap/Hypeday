package com.Hypeday.groups.entity;

import com.Hypeday.groups.enums.GroupRole;
import com.Hypeday.groups.enums.GroupType;
import com.Hypeday.user.entity.User;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "friend_groups") // "group" is a reserved word in SQL
public class Group {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long adminId;

    @Column(nullable = false, length = 40)
    private String adminName;

    @Column(nullable = false, length = 40)
    private String groupName;


    @Column(length = 80)
    private String tagline;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private GroupType type;

    @Column(length = 30)
    private String icon; // e.g. "backpack"; the app maps it to an image

    public String getTagline() {
        return tagline;
    }

    public void setTagline(String tagline) {
        this.tagline = tagline;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAdminId() {
        return adminId;
    }

    public void setAdminId(Long adminId) {
        this.adminId = adminId;
    }

    public String getAdminName() {
        return adminName;
    }

    public void setAdminName(String adminName) {
        this.adminName = adminName;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public GroupType getType() {
        return type;
    }

    public void setType(GroupType type) {
        this.type = type;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public List<GroupMember> getMembers() {
        return members;
    }

    public void setMembers(List<GroupMember> members) {
        this.members = members;
    }

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    // cascade: saving the group also saves its members in the same transaction
    @OneToMany(mappedBy = "group", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<GroupMember> members = new ArrayList<>();

    protected Group() {} // for JPA

    public Group(String groupName, String tagline, GroupType type, String icon) {
        this.groupName = groupName;
        this.tagline = tagline;
        this.type = type;
        this.icon = icon;
    }

    public void addMember(User user, GroupRole role) {
        members.add(new GroupMember(this, user, role));
    }


}