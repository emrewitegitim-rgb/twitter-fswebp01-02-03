package com.workintech.twitter.repository;

import com.workintech.twitter.entity.Retweet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RetweetRepository extends JpaRepository<Retweet, Long> {
    void deleteByUserIdAndTweetId(Long userId, Long tweetId);
    long countByTweetId(Long tweetId);
}
