package com.jspiders.taskapi.controllers;

import com.jspiders.taskapi.data.tags.CreateTagRequest;
import com.jspiders.taskapi.services.impl.TagServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/tags")
@RequiredArgsConstructor
@Slf4j
public class TagController {
    private final TagServiceImpl tagServiceImpl;

    @PostMapping
    ResponseEntity<String> create_a_tag(@RequestBody CreateTagRequest createTagRequest){
        log.info("inside create_a_tag()");

        return tagServiceImpl.addTag(createTagRequest);

    }
}
