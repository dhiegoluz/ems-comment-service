package com.ems.comments.api.client.impl;

import com.ems.comments.api.client.CommentModarationClientBadGatewayException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Component
@RequiredArgsConstructor
public class RestClientFactory {

    private final RestClient.Builder restClient;

    public RestClient commentModerationRestClient() {

        return restClient
                .defaultStatusHandler(HttpStatusCode::isError, (request, response) -> {
                    throw new CommentModarationClientBadGatewayException();
                })
                .requestFactory(generateClientHttpFactory())
                .baseUrl("http://localhost:8081").build();
    }

    private ClientHttpRequestFactory generateClientHttpFactory() {

        SimpleClientHttpRequestFactory simpleClientHttpRequestFactory = new SimpleClientHttpRequestFactory();

        simpleClientHttpRequestFactory.setReadTimeout(Duration.ofSeconds(5));
        simpleClientHttpRequestFactory.setConnectTimeout(Duration.ofSeconds(5));

        return simpleClientHttpRequestFactory;
    }
}
