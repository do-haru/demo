package com.example.demo.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class InstagramProfileDto {

    private long followersCount;
    private long mediaCount;
    private long reach;
    private String id;
}
