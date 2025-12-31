package com.devank.projects.loveable_clone.entities;

import java.time.Instant;

public class ProjectFile {

    Long id;
    Project project;
    String path ;
    String minIoObjectKey;
    Instant createdAt;
    Instant updatedAt;

    User createdBy;
    User updatedBy;


}
