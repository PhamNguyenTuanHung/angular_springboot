package com.angularspringbootecommerce.backend.mappers;

import com.angularspringbootecommerce.backend.dtos.request.MessageRequest;
import com.angularspringbootecommerce.backend.dtos.response.MessageResponse;
import com.angularspringbootecommerce.backend.models.mongo.ChatMessage;
import org.mapstruct.Mapper;
@Mapper(componentModel = "spring")
public interface MessageMapper {
    ChatMessage toMessage(MessageRequest messageRequest);
    MessageResponse toMessageResponse(ChatMessage chatMessage);
}
