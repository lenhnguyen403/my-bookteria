/*
 * FileMgmtRepository.java
 *
 * Copyright (c) 2025 Nguyen. All rights reserved.
 * This software is the confidential and proprietary information of Nguyen.
 */

package com.myapp.file_service.repository;

import com.myapp.file_service.entity.FileMgmt;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

/**
 * FileMgmtRepository.java
 *
 * @author Nguyen
 */
@Repository
public interface FileMgmtRepository extends MongoRepository<FileMgmt, String> {
}
