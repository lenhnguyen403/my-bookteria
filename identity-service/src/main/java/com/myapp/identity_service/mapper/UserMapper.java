/*
 * UserMapper.java
 *
 * Copyright (c) 2025 Nguyen. All rights reserved.
 * This software is the confidential and proprietary information of Nguyen.
 */

package com.myapp.identity_service.mapper;

import com.myapp.identity_service.dto.request.UserCreationRequest;
import com.myapp.identity_service.dto.request.UserUpdateRequest;
import com.myapp.identity_service.dto.response.UserResponse;
import com.myapp.identity_service.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

/**
 * UserMapper.java
 *
 * @author Nguyen
 */
@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreationRequest request);

    UserResponse toUserResponse(User user);

    @Mapping(target = "roles", ignore = true)
    void updateUser(@MappingTarget User user, UserUpdateRequest request);
}
