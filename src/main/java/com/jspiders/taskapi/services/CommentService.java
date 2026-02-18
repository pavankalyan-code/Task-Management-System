package com.jspiders.taskapi.services;

import com.jspiders.taskapi.data.comments.Comment;
import com.jspiders.taskapi.data.comments.CreateCommentRequest;
import org.springframework.http.ResponseEntity;

public interface CommentService {
    ResponseEntity<Comment> addComment(CreateCommentRequest createCommentRequest);
}
