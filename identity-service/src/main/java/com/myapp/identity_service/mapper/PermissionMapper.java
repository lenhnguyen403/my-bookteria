/*
 * PermissionMapper.java
 *
 * Copyright (c) 2025 Nguyen. All rights reserved.
 * This software is the confidential and proprietary information of Nguyen.
 */

package com.myapp.identity_service.mapper;

import com.myapp.identity_service.dto.request.PermissionRequest;
import com.myapp.identity_service.dto.response.PermissionResponse;
import com.myapp.identity_service.entity.Permission;
import org.mapstruct.Mapper;

/**
 * PermissionMapper.java
 *
 * @author Nguyen
 */
@Mapper(componentModel = "spring")
public interface PermissionMapper {
    Permission toPermission(PermissionRequest request);

    PermissionResponse toPermissionResponse(Permission permission);
}
