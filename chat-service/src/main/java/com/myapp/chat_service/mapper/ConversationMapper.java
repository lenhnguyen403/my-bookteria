/*
 * ConversationMapper.java
 *
 * Copyright (c) 2025 Nguyen. All rights reserved.
 * This software is the confidential and proprietary information of Nguyen.
 */

package com.myapp.chat_service.mapper;

import com.myapp.chat_service.dto.response.ConversationResponse;
import com.myapp.chat_service.entity.Conversation;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * ConversationMapper.java
 *
 * @author Nguyen
 */
@Mapper(componentModel = "spring")
public interface ConversationMapper {
    ConversationResponse toConversationResponse(Conversation conversation);

    List<ConversationResponse> toConversationResponseList(List<Conversation> conversations);
}
