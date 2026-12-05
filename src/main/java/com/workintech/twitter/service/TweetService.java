package com.workintech.twitter.service;

import com.workintech.twitter.entity.Tweet;

public interface TweetService {
    Tweet createTweet(Long userId, String content);
    Tweet getTweetById(Long id);

}
