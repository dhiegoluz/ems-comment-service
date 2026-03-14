package com.ems.comments.api.controller;

import com.ems.comments.api.client.CommentModerationClient;
import com.ems.comments.api.model.CommentInput;
import com.ems.comments.api.model.CommentOutput;
import com.ems.comments.api.model.ModerationOutput;
import com.ems.comments.domain.model.Comment;
import com.ems.comments.domain.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.OffsetDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentRepository commentRepository;

    private final CommentModerationClient commentModerationClient;

    @PostMapping
    public CommentOutput saveComment(@RequestBody CommentInput commentInput) {

        Comment commentEntity = Comment.builder().id(UUID.randomUUID())
                .text(commentInput.getText())
                .author(commentInput.getAuthor())
                .createddAt(OffsetDateTime.now()).build();

        ModerationOutput response = commentModerationClient.getResponse(commentInput);

        if(response.isApproved())
            commentRepository.save(commentEntity);

        return getCommentOutput(commentEntity);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public CommentOutput getCommentById(@PathVariable UUID id) {

        Comment commentEntity = commentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        return getCommentOutput(commentEntity);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Page<CommentOutput> getComments(@PageableDefault Pageable pegeable) {
        return commentRepository.findAll(pegeable).map(this::getCommentOutput);
    }

    private CommentOutput getCommentOutput(Comment commentEntity) {

        return CommentOutput.builder().author(commentEntity.getAuthor())
                .text(commentEntity.getText())
                .id(commentEntity.getId().toString())
                .createdAt(commentEntity.getCreateddAt().toString()).build();
    }
}
