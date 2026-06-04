package com.example.demo.service;

import com.example.demo.dto.InstagramProfileDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class InstagramService {

    @Value("${instagram.api-url}")
    private String apiUrl;

    @Value("${instagram.access-token}")
    private String accessToken;

    @Value("${instagram.user-id}")
    private String userId;

    public InstagramProfileDto getProfile() {
        RestClient restClient = RestClient.create();

        Map response = restClient.get()
                .uri(apiUrl + "/me?fields=followers_count,media_count&access_token=" + accessToken)
                .retrieve()
                .body(Map.class);

        return InstagramProfileDto.builder()
                .id((String) response.get("id"))
                .followersCount(((Number) response.get("followers_count")).longValue())
                .mediaCount(((Number) response.get("media_count")).longValue())
                .build();
    }
}
