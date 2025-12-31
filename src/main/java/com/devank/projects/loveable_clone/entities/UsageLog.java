package com.devank.projects.loveable_clone.entities;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@FieldDefaults(level = AccessLevel.PRIVATE)
public class UsageLog {

    Long id;
    User user;
    Project project ;

    String action ;
    Long tokens_used;
    Long duration_ms;
    String jsonb;
    Instant createdAt;
}
