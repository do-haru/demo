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
        System.out.println("========================");
    }
}
