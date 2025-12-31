package com.devank.projects.loveable_clone.entities;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatMessage {

    Long id;
    Project project;
    User user;
    ChatRole chatRole;
    String content;
    Object toolCalls;
    String toolCallId;
    Integer tokensUsed;
    Instant createdAt;
}

