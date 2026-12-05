package com.Hypeday.user.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user_contacts",
        uniqueConstraints = @UniqueConstraint(columnNames = {"owner_id", "phone"}))
public class UserContact {


    public UserContact() {}                       // JPA needs an empty one

    public UserContact(User owner, String phone) {
        this.owner = owner;
        this.phone = phone;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_id")
    private User owner;

    @Column(nullable = false, length = 15)
    private String phone;     // always "+91XXXXXXXXXX"
}