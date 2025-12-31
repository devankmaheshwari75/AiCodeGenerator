package com.devank.projects.loveable_clone.controllers;

import com.devank.projects.loveable_clone.dto.project.InviteMemberRequest;
import com.devank.projects.loveable_clone.dto.project.MemberResponse;
import com.devank.projects.loveable_clone.dto.project.ProjectMember;
import com.devank.projects.loveable_clone.dto.project.UpdateMemberRole;
import com.devank.projects.loveable_clone.services.ProjectMemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects/{projectId}/members")
@RequiredArgsConstructor
public class ProjectMemberController {

    private final ProjectMemberService projectMemberService;

    @GetMapping
    public ResponseEntity<List<ProjectMember>> getProjectMembers(@PathVariable Long projectId ){
        Long userId = 1L;
        return ResponseEntity.ok(projectMemberService.getProjectMembers(projectId ,userId));

    }

    @PostMapping
    public ResponseEntity<MemberResponse> inviteMember(@PathVariable Long projectId , @RequestBody InviteMemberRequest request ){
        Long userId  = 1L;
        return ResponseEntity.status(HttpStatus.CREATED).body(projectMemberService.inviteMember(projectId , request , userId));

    }


    @PatchMapping("/{memberId}")
    public ResponseEntity<MemberResponse> updateMemberRole(@PathVariable Long projectId , @PathVariable Long memberId , @RequestBody UpdateMemberRole request ){
        Long userId = 1L;

        return ResponseEntity.ok(projectMemberService.updateMemberRole(projectId , memberId ,userId  , request));
    }

    @DeleteMapping("/{memberId}")
    public ResponseEntity<MemberResponse> deleteMember(@PathVariable Long memberId , @PathVariable Long projectId ){
        Long userId =1L;

        return ResponseEntity.ok(projectMemberService.deleteProjectMember(projectId , memberId ,userId ));

    }






}
