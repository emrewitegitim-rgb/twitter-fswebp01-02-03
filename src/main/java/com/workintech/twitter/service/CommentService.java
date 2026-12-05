package com.workintech.twitter.service;

import com.workintech.twitter.entity.Comment;

import java.util.List;

public interface CommentService {
    Comment createComment(Long userId, Long tweetId, String content);
    Comment deleteComment(Long commentId);
    List<Comment> getCommentsByTweetId(Long tweetId);
}
