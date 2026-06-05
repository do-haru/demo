package com.example.demo.service;

import com.example.demo.dto.InstagramMediaDto;
import com.example.demo.dto.InstagramProfileDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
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

        // 팔로워 수, 게시물 수 조회
        Map profileResponse = restClient.get()
                .uri(apiUrl + "/me?fields=followers_count,media_count&access_token=" + accessToken)
                .retrieve()
                .body(Map.class);

        // 도달 수 조회
        Map insightsResponse = restClient.get()
                .uri(apiUrl + "/me/insights?metric=reach&period=day&access_token=" + accessToken)
                .retrieve()
                .body(Map.class);

        List<Map> data = (List<Map>) insightsResponse.get("data");
        List<Map> values = (List<Map>) data.get(0).get("values");
        long reach = ((Number) values.get(1).get("value")).longValue();

        return InstagramProfileDto.builder()
                .id((String) profileResponse.get("id"))
                .followersCount(((Number) profileResponse.get("followers_count")).longValue())
                .mediaCount(((Number) profileResponse.get("media_count")).longValue())
                .reach(reach)
                .build();
    }

    public List<InstagramMediaDto> getAllMediaInsights() {
        RestClient restClient = RestClient.create();

        // 전체 게시물 목록 조회
        Map mediaListResponse = restClient.get()
                .uri(apiUrl + "/me/media?fields=id&access_token=" + accessToken)
                .retrieve()
                .body(Map.class);

        List<Map> mediaList = (List<Map>) mediaListResponse.get("data");
        return mediaList.stream()
                .map(media -> getMediaInsights((String) media.get("id")))
                .toList();
    }

    public InstagramMediaDto getMediaInsights(String mediaId) {
        RestClient restClient = RestClient.create();

        // 좋아요 수, 댓글 수, 게시물 유형, 게시 시각 조회
        Map mediaResponse = restClient.get()
                .uri(apiUrl + "/" + mediaId + "?fields=like_count,comments_count,media_type,timestamp&access_token=" + accessToken)
                .retrieve()
                .body(Map.class);

        long likeCount = ((Number) mediaResponse.get("like_count")).longValue();
        long commentsCount = ((Number) mediaResponse.get("comments_count")).longValue();
        String mediaType = (String) mediaResponse.get("media_type");
        String timestamp = (String) mediaResponse.get("timestamp");

        // 특정 게시물 도달 수, 조회 수, 저장 수, 공유 수 조회
        Map insightsResponse = restClient.get()
                .uri(apiUrl + "/" + mediaId + "/insights?metric=reach,views,saved,shares&access_token=" + accessToken)
                .retrieve()
                .body(Map.class);

        List<Map> data = (List<Map>) insightsResponse.get("data");
        long reach = ((Number) ((List<Map>) data.get(0).get("values")).get(0).get("value")).longValue();
        long views = ((Number) ((List<Map>) data.get(1).get("values")).get(0).get("value")).longValue();
        long saved = ((Number) ((List<Map>) data.get(2).get("values")).get(0).get("value")).longValue();
        long shares = ((Number) ((List<Map>) data.get(3).get("values")).get(0).get("value")).longValue();

        // IMAGE일 경우에만 follows, profile_activity 조회
        String follows;
        String profileActivity;
        if ("IMAGE".equals(mediaType) || "CAROUSEL_ALBUM".equals(mediaType)) {
            Map followsResponse = restClient.get()
                    .uri(apiUrl + "/" + mediaId + "/insights?metric=follows&access_token=" + accessToken)
                    .retrieve()
                    .body(Map.class);
            List<Map> followsData = (List<Map>) followsResponse.get("data");
            follows = String.valueOf(((Number) ((List<Map>) followsData.get(0).get("values")).get(0).get("value")).longValue());

            Map profileActivityResponse = restClient.get()
                    .uri(apiUrl + "/" + mediaId + "/insights?metric=profile_activity&access_token=" + accessToken)
                    .retrieve()
                    .body(Map.class);
            List<Map> profileActivityData = (List<Map>) profileActivityResponse.get("data");
            profileActivity = String.valueOf(((Number) ((List<Map>) profileActivityData.get(0).get("values")).get(0).get("value")).longValue());
        } else {
            follows = "NONE";
            profileActivity = "NONE";
        }

        return InstagramMediaDto.builder()
                .mediaId(mediaId)
                .mediaType(mediaType)
                .timestamp(timestamp)
                .reach(reach)
                .views(views)
                .saved(saved)
                .shares(shares)
                .likeCount(likeCount)
                .commentsCount(commentsCount)
                .follows(follows)
                .profileActivity(profileActivity)
                .build();
    }
}
