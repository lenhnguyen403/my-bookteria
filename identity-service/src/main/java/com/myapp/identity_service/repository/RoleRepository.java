/*
 * RoleRepository.java
 *
 * Copyright (c) 2025 Nguyen. All rights reserved.
 * This software is the confidential and proprietary information of Nguyen.
 */

package com.myapp.identity_service.repository;

import com.myapp.identity_service.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * RoleRepository.java
 *
 * @author Nguyen
 */
@Repository
public interface RoleRepository extends JpaRepository<Role, String> {
}
