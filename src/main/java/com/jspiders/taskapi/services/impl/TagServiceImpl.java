package com.jspiders.taskapi.services.impl;

import com.jspiders.taskapi.data.tags.CreateTagRequest;
import com.jspiders.taskapi.data.tags.TagRepository;
import com.jspiders.taskapi.data.tags.Tags;
import com.jspiders.taskapi.services.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;
@Service
@RequiredArgsConstructor
public class TagServiceImpl implements TagService {
    private final ObjectMapper mapper;
    private final TagRepository tagRepository;
    @Override
    public ResponseEntity<String> addTag(CreateTagRequest createTagRequest) {
        Tags tags=mapper.convertValue(createTagRequest, Tags.class);
        tagRepository.save(tags);

        return ResponseEntity.ok("tag created");
    }
}
