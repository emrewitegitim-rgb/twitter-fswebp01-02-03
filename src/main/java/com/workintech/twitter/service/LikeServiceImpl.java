package com.workintech.twitter.service;

import com.workintech.twitter.exception.TwitterException;
import org.springframework.http.HttpStatus;
import com.workintech.twitter.entity.Like;
import com.workintech.twitter.entity.Tweet;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.repository.LikeRepository;
import com.workintech.twitter.repository.TweetRepository;
import com.workintech.twitter.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class LikeServiceImpl implements LikeService{
    private final LikeRepository likeRepository;
    private final UserRepository userRepository;
    private final TweetRepository tweetRepository;

    public LikeServiceImpl(LikeRepository likeRepository, UserRepository userRepository, TweetRepository tweetRepository) {
        this.likeRepository = likeRepository;
        this.userRepository = userRepository;
        this.tweetRepository = tweetRepository;
    }

    @Override
    public void likeTweet(Long userId, Long tweetId) {
        User user = userRepository.findById(userId).orElseThrow(()-> new TwitterException("User not found!", HttpStatus.NOT_FOUND));
        Tweet tweet = tweetRepository.findById(tweetId).orElseThrow(()-> new TwitterException("Tweet not found!", HttpStatus.NOT_FOUND));
        Like like = new Like();
        like.setUser(user);
        like.setTweet(tweet);
        likeRepository.save(like);
    }

    @Override
    public void dislikeTweet(Long userId, Long tweetId) {
        likeRepository.deleteByUserIdAndTweetId(userId, tweetId);
    }

    @Override
    public long getLikeCount(Long tweetId) {
        return likeRepository.countByTweetId(tweetId);
    }
}
