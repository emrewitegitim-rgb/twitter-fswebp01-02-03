package com.workintech.twitter.service;

import com.workintech.twitter.exception.TwitterException;
import org.springframework.http.HttpStatus;
import com.workintech.twitter.entity.Retweet;
import com.workintech.twitter.entity.Tweet;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.repository.RetweetRepository;
import com.workintech.twitter.repository.TweetRepository;
import com.workintech.twitter.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class RetweetServiceImpl implements RetweetService{
    private final UserRepository userRepository;
    private final TweetRepository tweetRepository;
    private final RetweetRepository retweetRepository;

    public RetweetServiceImpl(UserRepository userRepository, TweetRepository tweetRepository, RetweetRepository retweetRepository) {
        this.userRepository = userRepository;
        this.tweetRepository = tweetRepository;
        this.retweetRepository = retweetRepository;
    }

    @Override
    public void retweet(Long userId, Long tweetId) {
        User user = userRepository.findById(userId).orElseThrow(()-> new TwitterException("User not found!", HttpStatus.NOT_FOUND));
        Tweet tweet = tweetRepository.findById(tweetId).orElseThrow(()-> new TwitterException("Tweet not found!", HttpStatus.NOT_FOUND));
        Retweet retweet = new Retweet();
        retweet.setUser(user);
        retweet.setTweet(tweet);
        retweetRepository.save(retweet);
    }

    @Override
    public void deleteRetweet(Long userId, Long tweetId) {
        retweetRepository.deleteByUserIdAndTweetId(userId, tweetId);
    }

    @Override
    public long getRetweetCount(Long tweetId) {
        return retweetRepository.countByTweetId(tweetId);
    }
}
