package com.devank.projects.loveable_clone.services;

import com.devank.projects.loveable_clone.dto.project.InviteMemberRequest;
import com.devank.projects.loveable_clone.dto.project.MemberResponse;
import com.devank.projects.loveable_clone.dto.project.ProjectMember;
import com.devank.projects.loveable_clone.dto.project.UpdateMemberRole;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface ProjectMemberService {
     List<ProjectMember> getProjectMembers(Long projectId, Long userId);

     MemberResponse inviteMember(Long projectId, InviteMemberRequest request, Long userId);

     MemberResponse updateMemberRole(Long projectId, Long memberId, Long userId, UpdateMemberRole request);

     MemberResponse deleteProjectMember(Long projectId, Long memberId, Long userId);
}
