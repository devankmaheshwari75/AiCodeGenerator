package com.devank.projects.loveable_clone.services;

import com.devank.projects.loveable_clone.dto.project.ProjectRequest;
import com.devank.projects.loveable_clone.dto.project.ProjectResponse;
import com.devank.projects.loveable_clone.dto.project.ProjectSummaryResponse;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface ProjectService {

    List<ProjectSummaryResponse> getUserProjects(Long userId);


     ProjectResponse getUserProjectById(Long id , Long userId);

     ProjectResponse createProject(ProjectRequest projectRequest, Long userId);

     ProjectResponse updateProject(Long id, ProjectRequest request  , Long userId);



    void softDelete(Long id, Long userId);
}
