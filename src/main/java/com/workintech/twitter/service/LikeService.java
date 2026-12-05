package com.workintech.twitter.service;

public interface LikeService {
    void likeTweet(Long userId, Long tweetId);
    void dislikeTweet(Long userId, Long tweetId);
    long getLikeCount(Long tweetId);
}
