/*
 * FileData.java
 *
 * Copyright (c) 2025 Nguyen. All rights reserved.
 * This software is the confidential and proprietary information of Nguyen.
 */

package com.myapp.file_service.dto.response;

import org.springframework.core.io.Resource;

/**
 * FileData.java
 *
 * @author Nguyen
 */
public record FileData(String contentType, Resource resource) { }
