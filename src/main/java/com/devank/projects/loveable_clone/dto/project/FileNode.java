package com.devank.projects.loveable_clone.dto.project;

import java.time.Instant;

public record FileNode(

        String type ,
        String path ,
        Instant modifiedAt,
        Long size
) {
}
