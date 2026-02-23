/*
 * RoleMapper.java
 *
 * Copyright (c) 2025 Nguyen. All rights reserved.
 * This software is the confidential and proprietary information of Nguyen.
 */

package com.myapp.identity_service.mapper;

import com.myapp.identity_service.dto.request.RoleRequest;
import com.myapp.identity_service.dto.response.RoleResponse;
import com.myapp.identity_service.entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * RoleMapper.java
 *
 * @author Nguyen
 */
@Mapper(componentModel = "spring")
public interface RoleMapper {
    @Mapping(target = "permissions", ignore = true)
    Role toRole(RoleRequest request);

    RoleResponse toRoleResponse(Role role);
}
