package com.example.greennest.garden.entity;

import com.example.greennest.user.User;
import jakarta.persistence.*;

@Entity
@Table(name = "gardens", indexes = {
        @Index(name = "idx_gardens_user_id", columnList = "user_id")
})
public class Garden {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 120)
    private String location;

    @Column(length = 500)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User owner;

    protected Garden() {
    }

    public Garden(String name, String location, String description, User owner) {
        this.name = name;
        this.location = location;
        this.description = description;
        this.owner = owner;
    }

    public void updateDetails(String name, String location, String description) {
        this.name = name;
        this.location = location;
        this.description = description;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }
    public User getOwner() { return owner; }
}
