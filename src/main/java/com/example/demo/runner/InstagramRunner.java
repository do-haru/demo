package com.example.demo.runner;

import com.example.demo.service.InstagramService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InstagramRunner implements CommandLineRunner {

    private final InstagramService instagramService;

    @Override
    public void run(String... args) {
        var profile = instagramService.getProfile();
        System.out.println("=== Instagram Profile ===");
        System.out.println("ID: " + profile.getId());
        System.out.println("팔로워 수: " + profile.getFollowersCount());
        System.out.println("게시물 수: " + profile.getMediaCount());
        System.out.println("도달 수: " + profile.getReach());
        System.out.println("========================");

        var mediaList = instagramService.getAllMediaInsights();
        mediaList.forEach(media -> {
            System.out.println("=== Instagram Media Insights ===");
            System.out.println("게시물 ID: " + media.getMediaId());
            System.out.println("게시물 유형: " + media.getMediaType());
            System.out.println("게시 시각: " + media.getTimestamp());
            System.out.println("게시물 도달 수: " + media.getReach());
            System.out.println("게시물 조회 수: " + media.getViews());
            System.out.println("게시물 저장 수: " + media.getSaved());
            System.out.println("게시물 공유 수: " + media.getShares());
            System.out.println("게시물 좋아요 수: " + media.getLikeCount());
            System.out.println("게시물 댓글 수: " + media.getCommentsCount());
            System.out.println("게시물 팔로우 수: " + media.getFollows());
            System.out.println("게시물 프로필 활동: " + media.getProfileActivity());
            System.out.println("================================");
        });
    }
}
