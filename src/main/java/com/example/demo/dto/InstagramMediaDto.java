package com.example.demo.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class InstagramMediaDto {

    private String mediaId;
    private String mediaType;
    private String timestamp;
    private String follows;
    private String profileActivity;
    private long reach;
    private long views;
    private long saved;
    private long shares;
    private long likeCount;
    private long commentsCount;
}
