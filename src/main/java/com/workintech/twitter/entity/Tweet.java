package com.workintech.twitter.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.yaml.snakeyaml.events.Event;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="tweet", schema="wit")
public class Tweet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String content;

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    @OneToMany(mappedBy = "tweet")
    private List<Comment> comments = new ArrayList<>();;

    @OneToMany(mappedBy = "tweet")
    private List<Like> likes = new ArrayList<>();;

    @OneToMany(mappedBy = "tweet")
    private List<Retweet> retweets = new ArrayList<>();;
}
