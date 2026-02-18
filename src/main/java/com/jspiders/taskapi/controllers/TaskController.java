package com.jspiders.taskapi.controllers;

import com.jspiders.taskapi.data.comments.Comment;
import com.jspiders.taskapi.data.comments.CreateCommentRequest;
import com.jspiders.taskapi.data.tasks.AssignTagToTaskResponse;
import com.jspiders.taskapi.data.tasks.CreateTaskRequest;
import com.jspiders.taskapi.data.tasks.Task;
import com.jspiders.taskapi.services.TaskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

//@RequiredArgsConstructor

@RequiredArgsConstructor
@RestController
@Slf4j
@RequestMapping("/api/v1/tasks")
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    ResponseEntity<Task> createTask(@RequestBody CreateTaskRequest createTaskRequest)
    {
        log.info("inside createTask {}",createTaskRequest);
        return taskService.createTask(createTaskRequest);
    }

    @PostMapping("/{taskId}/comments")
    ResponseEntity<Comment> add_Comment_to_A_Task(@PathVariable Long taskId, @RequestBody CreateCommentRequest createCommentRequest){
         return taskService.add_comment_to_a_task(taskId,createCommentRequest);
    }

    @PostMapping("/{taskId}/tags/{tagId}")
    ResponseEntity<AssignTagToTaskResponse> assignTagToTask(@PathVariable Long taskId,
                                                            @PathVariable Long tagId){
        log.info("assign tag to task()");
        return taskService.addTagToTask(taskId,tagId);
    }


}
