package com.ems.comments.api.client;


import com.ems.comments.api.model.CommentInput;
import com.ems.comments.api.model.ModerationOutput;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

@HttpExchange("/api/moderate")
public interface CommentModerationClient {

    @PostExchange
    ModerationOutput getResponse(@RequestBody CommentInput commentInput);

}
