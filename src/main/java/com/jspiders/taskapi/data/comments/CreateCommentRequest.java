package com.jspiders.taskapi.data.comments;

import lombok.Data;

@Data
public class CreateCommentRequest {
    private String text;
    private Long userId;

}
