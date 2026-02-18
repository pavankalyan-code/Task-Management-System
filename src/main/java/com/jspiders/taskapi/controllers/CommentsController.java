package com.jspiders.taskapi.controllers;

import com.jspiders.taskapi.data.comments.Comment;
import com.jspiders.taskapi.data.comments.CreateCommentRequest;
import com.jspiders.taskapi.services.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@Slf4j
@RequestMapping("/api/v1/comments")
public class CommentsController {
    private final CommentService commentService;
    @PostMapping("/{taskid}")
    ResponseEntity<Comment> addComment(@RequestBody  CreateCommentRequest createCommentRequest){
        log.info("addComment");
        return commentService.addComment(createCommentRequest);

    }

}
