package com.jspiders.taskapi.services.impl;

import com.jspiders.taskapi.data.comments.Comment;
import com.jspiders.taskapi.data.comments.CommentRepository;
import com.jspiders.taskapi.data.comments.CreateCommentRequest;
import com.jspiders.taskapi.data.tasks.Task;
import com.jspiders.taskapi.data.users.AppUser;
import com.jspiders.taskapi.data.users.AppUserRepository;
import com.jspiders.taskapi.services.CommentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
@Service
@RequiredArgsConstructor
@Slf4j
public class CommentServiceImpl implements CommentService {
    private final AppUserRepository appUserRepository;
    private final ObjectMapper mapper;
    private final CommentRepository commentRepository;


    @Override
    public ResponseEntity<Comment> addComment(CreateCommentRequest createCommentRequest) {
//        log.info("inside createTask {}",createTaskRequest);
//
//
//        //validate the userId if not present Throw NoSuchElementFoundException
//        AppUser appUser=appUserRepository.findById(createTaskRequest.getUserId()).orElseThrow();
//
//        //Convert createTaskRequest to Task Entity
//        Task task = mapper.convertValue(createTaskRequest, Task.class);
//
//        //set created and updated Dates
//        task.setCreatedAt(LocalDate.now().toString());
//        task.setUpdatedAt(LocalDate.now().toString());
//        task.setAppUser(appUser);
//
//        //save the task to db
//        Task savedTask = taskRepository.save(task);
//
//        //return the response with savedTask
//        return ResponseEntity.status(HttpStatus.CREATED).body(savedTask);

//
//        log.info("addComment()",createCommentRequest);
//        AppUser appUser=appUserRepository.findById(createCommentRequest.getUserId()).orElseThrow();
//        Comment comment=mapper.convertValue(createCommentRequest, Comment.class);
//        comment.setCreatedAt(LocalDate.now());
//        comment.setAppUser1(appUser);
//        Comment comment1=commentRepository.save(comment);
//
//
//        return ResponseEntity.status(HttpStatus.CREATED).body(comment);
        return null;
    }
}
