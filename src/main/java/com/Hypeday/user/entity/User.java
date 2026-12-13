package com.Hypeday.user.entity;

import com.Hypeday.user.enums.BirthdayVisibility;
import com.Hypeday.user.enums.Role;
import com.Hypeday.user.enums.UserStatus;
import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true , name = "user_number")
    private String phone;              // FIX: String, int is too small for 10 digits
    private String name;
    @Column(unique = true)
    private String username;
    private String avatarUrl;
    private String bio;
    private String email;
    private String gender;
    private String city;
    private String college;
    private LocalDate birthday;        // FIX: no default; the user enters it later
    private boolean showBirthYear = false;
    @Enumerated(EnumType.STRING)       // stores "FRIENDS", not a number
    private BirthdayVisibility birthdayVisibility = BirthdayVisibility.FRIENDS;
    @Enumerated(EnumType.STRING)
    private UserStatus status = UserStatus.ACTIVE;
    @Enumerated(EnumType.STRING)
    private Role role = Role.USER;
    private boolean profileCompleted = false;  // FIX: gave it a default
    private boolean isMinor = false;
    private String fcmToken;
    private Instant lastLoginAt;

    public Set<String> getContacts() {
        return contacts;
    }

    public void setContacts(Set<String> contacts) {
        this.contacts = contacts;
    }

    @ElementCollection
    @CollectionTable(
            name = "user_contacts",
            joinColumns = @JoinColumn(name = "user_id")
    )
    @Column(name = "phone_number", nullable = false)
    private Set<String> contacts = new HashSet<>();



    public List<String> getFriends() {
        return friends;
    }

    public void setFriends(List<String> friends) {
        this.friends = friends;
    }

    private List<String> friends;
    public Instant getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public boolean isShowBirthYear() {
        return showBirthYear;
    }

    public void setShowBirthYear(boolean showBirthYear) {
        this.showBirthYear = showBirthYear;
    }

    public BirthdayVisibility getBirthdayVisibility() {
        return birthdayVisibility;
    }

    public void setBirthdayVisibility(BirthdayVisibility birthdayVisibility) {
        this.birthdayVisibility = birthdayVisibility;
    }

    public UserStatus getStatus() {
        return status;
    }

    public void setStatus(UserStatus status) {
        this.status = status;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isProfileCompleted() {
        return profileCompleted;
    }

    public void setProfileCompleted(boolean profileCompleted) {
        this.profileCompleted = profileCompleted;
    }

    public boolean isMinor() {
        return isMinor;
    }

    public void setMinor(boolean minor) {
        isMinor = minor;
    }

    public String getFcmToken() {
        return fcmToken;
    }

    public void setFcmToken(String fcmToken) {
        this.fcmToken = fcmToken;
    }

    public Instant getLastLoginAt() {
        return lastLoginAt;
    }

    public void setLastLoginAt(Instant lastLoginAt) {
        this.lastLoginAt = lastLoginAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();

    public User() {}

    public User(String phone) {
        this.phone = phone;
    }

    // getters and setters: right-click > Generate > Getter and Setter > select all
}