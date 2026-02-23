/*
 * ChatMessageMapper.java
 *
 * Copyright (c) 2025 Nguyen. All rights reserved.
 * This software is the confidential and proprietary information of Nguyen.
 */

package com.myapp.chat_service.mapper;

import com.myapp.chat_service.dto.request.ChatMessageRequest;
import com.myapp.chat_service.dto.response.ChatMessageResponse;
import com.myapp.chat_service.entity.ChatMessage;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * ChatMessageMapper.java
 *
 * @author Nguyen
 */
@Mapper(componentModel = "spring")
public interface ChatMessageMapper {
    ChatMessageResponse toChatMessageResponse(ChatMessage chatMessage);

    ChatMessage toChatMessage(ChatMessageRequest request);

    List<ChatMessageResponse> toChatMessageResponse(List<ChatMessage> chatMessages);
}
