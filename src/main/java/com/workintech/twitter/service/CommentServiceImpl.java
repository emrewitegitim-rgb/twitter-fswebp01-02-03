package com.workintech.twitter.service;

import com.workintech.twitter.exception.TwitterException;
import org.springframework.http.HttpStatus;
import com.workintech.twitter.entity.Comment;
import com.workintech.twitter.entity.Tweet;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.repository.CommentRepository;
import com.workintech.twitter.repository.TweetRepository;
import com.workintech.twitter.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class CommentServiceImpl implements CommentService{
    private final UserRepository userRepository;
    private final TweetRepository tweetRepository;
    private final CommentRepository commentRepository;

    public CommentServiceImpl(UserRepository userRepository, TweetRepository tweetRepository, CommentRepository commentRepository) {
        this.userRepository = userRepository;
        this.tweetRepository = tweetRepository;
        this.commentRepository = commentRepository;
    }


    @Override
    public Comment createComment(Long userId, Long tweetId, String content) {
        User user = userRepository.findById(userId).orElseThrow(()-> new TwitterException("User not found!", HttpStatus.NOT_FOUND));
        Tweet tweet = tweetRepository.findById(tweetId).orElseThrow(()-> new TwitterException("Tweet not found!", HttpStatus.NOT_FOUND));
        Comment comment = new Comment();
        comment.setUser(user);
        comment.setTweet(tweet);
        comment.setContent(content);
        return commentRepository.save(comment);
    }

    @Override
    public Comment deleteComment(Long commentId) {
        Comment deletedComment = commentRepository.findById(commentId).orElseThrow(()-> new TwitterException("Comment not found!", HttpStatus.NOT_FOUND));
        commentRepository.delete(deletedComment);
        return deletedComment;
    }

    @Override
    public List<Comment> getCommentsByTweetId(Long tweetId) {
        return commentRepository.findByTweetId(tweetId);
    }
}
