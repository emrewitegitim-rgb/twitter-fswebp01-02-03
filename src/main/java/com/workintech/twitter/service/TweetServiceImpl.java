package com.workintech.twitter.service;

import com.workintech.twitter.exception.TwitterException;
import org.springframework.http.HttpStatus;
import com.workintech.twitter.entity.Tweet;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.repository.TweetRepository;
import com.workintech.twitter.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class TweetServiceImpl implements TweetService{
    private final UserRepository userRepository;
    private final TweetRepository tweetRepository;

    public TweetServiceImpl(UserRepository userRepository, TweetRepository tweetRepository) {
        this.userRepository = userRepository;
        this.tweetRepository = tweetRepository;
    }

    @Override
    public Tweet createTweet(Long userId, String content) {
        User user = userRepository.findById(userId).orElseThrow(()->new TwitterException("User not found!", HttpStatus.NOT_FOUND));
        Tweet tweet = new Tweet();
        tweet.setContent(content);
        tweet.setUser(user);
        return tweetRepository.save(tweet);
    }

    @Override
    public Tweet getTweetById(Long id) {
        return tweetRepository.findById(id).orElseThrow(()->new TwitterException("Tweet not found!", HttpStatus.NOT_FOUND));
    }
}
