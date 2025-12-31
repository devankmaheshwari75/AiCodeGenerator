package com.devank.projects.loveable_clone.controllers;

import com.devank.projects.loveable_clone.dto.project.FileContentResponse;
import com.devank.projects.loveable_clone.dto.project.FileNode;
import com.devank.projects.loveable_clone.services.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects/{projectId}/files")
@RequiredArgsConstructor
public class FileController {

    private  final FileService fileService;


    @GetMapping
    public ResponseEntity<List<FileNode>> getFileTree(@PathVariable Long projectId){

        Long userId= 1L;
        return ResponseEntity.ok(fileService.getFileTree(projectId , userId));

    }

    @GetMapping("/{*path")
    public ResponseEntity<FileContentResponse> getFile(@PathVariable Long projectId , @PathVariable  String path){
        Long userId =1L;
        return ResponseEntity.ok(fileService.getFileContent(projectId, path ,userId));

    }


}
