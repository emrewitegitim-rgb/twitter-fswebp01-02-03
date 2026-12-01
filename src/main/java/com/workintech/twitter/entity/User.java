package com.workintech.twitter.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="user", schema="wit")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String email;
    private String password;

    @OneToMany(mappedBy = "user")
    private List<Tweet> tweets = new ArrayList<>();;

    @OneToMany(mappedBy = "user")
    private List<Comment> comments = new ArrayList<>();;

    @OneToMany(mappedBy = "user")
    private List<Like> likes = new ArrayList<>();

    @OneToMany(mappedBy = "user")
    private List<Retweet> retweets = new ArrayList<>();;

    @ManyToMany
    @JoinTable(
            name = "follow",
            joinColumns = @JoinColumn(name = "user_id"), // The follower
            inverseJoinColumns = @JoinColumn(name = "followed_user_id") // The person being followed
    )
    private Set<User> following = new HashSet<>();

    // Users that follow THIS user (Inverse side)
    @ManyToMany(mappedBy = "following")
    private Set<User> followers = new HashSet<>();

}
