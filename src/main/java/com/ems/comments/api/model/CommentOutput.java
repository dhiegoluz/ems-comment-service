package com.ems.comments.api.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CommentOutput {

    private String id;
    private String text;
    private String author;
    private String createdAt;
}
