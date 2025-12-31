package com.devank.projects.loveable_clone.services;

import com.devank.projects.loveable_clone.dto.auth.UserProfileResponse;

public interface UserService {
     UserProfileResponse getProfile(Long userId);
}
