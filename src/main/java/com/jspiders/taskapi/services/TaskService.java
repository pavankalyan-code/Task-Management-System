package com.jspiders.taskapi.services;

import com.jspiders.taskapi.data.comments.Comment;
import com.jspiders.taskapi.data.comments.CreateCommentRequest;
import com.jspiders.taskapi.data.tasks.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface TaskService {
    ResponseEntity<Task> createTask(CreateTaskRequest createTaskRequest);
    ResponseEntity<List<Task>> getAllTasks();
    ResponseEntity<Task> getTaskById(Long taskId);
    ResponseEntity<String> updateTask(UpdateTaskRequest updateTaskRequest);
    ResponseEntity<String> deleteTaskById(Long taskId);
    ResponseEntity<AssignTagToTaskResponse> addTagToTask(Long taskId, Long tagId);
    ResponseEntity<Comment> add_comment_to_a_task(Long taskId, CreateCommentRequest createCommentRequest);

}
