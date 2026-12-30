package com.nikita.quizweb.dto;

import lombok.Data;

@Data
public class JoinLiveRequest {
    private Long eventId;
    private String name;
}
