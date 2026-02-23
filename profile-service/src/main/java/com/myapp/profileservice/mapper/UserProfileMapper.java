/*
 * UserProfileMapper.java
 *
 * Copyright (c) 2025 Nguyen. All rights reserved.
 * This software is the confidential and proprietary information of Nguyen.
 */

package com.myapp.profileservice.mapper;

import com.myapp.profileservice.dto.request.ProfileCreationRequest;
import com.myapp.profileservice.dto.request.UpdateProfileRequest;
import com.myapp.profileservice.dto.response.UserProfileResponse;
import com.myapp.profileservice.entity.UserProfile;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * UserProfileMapper.java
 *
 * @author Nguyen
 */
@Mapper(componentModel = "spring")
public interface UserProfileMapper {
    UserProfile toUserProfile(ProfileCreationRequest request);

    UserProfileResponse toUserProfileResponse(UserProfile entity);

    void update(@MappingTarget UserProfile entity, UpdateProfileRequest request);
}
