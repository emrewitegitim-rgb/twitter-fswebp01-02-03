package com.workintech.twitter.service;

public interface RetweetService {
    void retweet(Long userId, Long tweetId);
    void deleteRetweet(Long userId, Long tweetId);
    long getRetweetCount(Long tweetId);
}
