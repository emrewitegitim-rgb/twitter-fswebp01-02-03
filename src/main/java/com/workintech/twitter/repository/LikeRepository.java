package com.workintech.twitter.repository;

import com.workintech.twitter.entity.Like;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LikeRepository extends JpaRepository<Like, Long> {
    //SELECT count(*) FROM like WHERE tweet_id = id
    long countByTweetId(Long tweetId);
    void deleteByUserIdAndTweetId(Long userId, Long tweetId);
}
