/*
 * ProfileMapper.java
 *
 * Copyright (c) 2025 Nguyen. All rights reserved.
 * This software is the confidential and proprietary information of Nguyen.
 */

package com.myapp.identity_service.mapper;

import com.myapp.identity_service.dto.request.ProfileCreationRequest;
import com.myapp.identity_service.dto.request.UserCreationRequest;
import org.mapstruct.Mapper;

/**
 * ProfileMapper.java
 *
 * @author Nguyen
 */
@Mapper(componentModel = "spring")
public interface ProfileMapper {
    ProfileCreationRequest toProfileCreationRequest(UserCreationRequest request);
}
