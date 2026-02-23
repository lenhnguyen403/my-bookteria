/*
 * PostMapper.java
 *
 * Copyright (c) 2025 Nguyen. All rights reserved.
 * This software is the confidential and proprietary information of Nguyen.
 */

package com.myapp.post_service.mapper;

import com.myapp.post_service.dto.response.PostResponse;
import com.myapp.post_service.entity.Post;
import org.mapstruct.Mapper;

/**
 * PostMapper.java
 *
 * @author Nguyen
 */
@Mapper(componentModel = "spring")
public interface PostMapper {
    PostResponse toPostResponse(Post post);
}
