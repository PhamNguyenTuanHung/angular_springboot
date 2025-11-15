package com.angularspringbootecommerce.backend.services;

import com.angularspringbootecommerce.backend.dtos.request.MessageRequest;
import com.angularspringbootecommerce.backend.dtos.response.MessageResponse;
import com.angularspringbootecommerce.backend.mappers.MessageMapper;
import com.angularspringbootecommerce.backend.models.mongo.ChatMessage;
import com.angularspringbootecommerce.backend.models.mongo.ChatSession;
import com.angularspringbootecommerce.backend.repository.ChatMessageRepository;
import com.angularspringbootecommerce.backend.repository.ChatSessionRepository;
import com.angularspringbootecommerce.backend.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@AllArgsConstructor
@Service
public class ChatMessageService {
    private final ChatMessageRepository chatMessageRepository;
    private final ChatSessionRepository chatSessionRepository;
    private final MessageMapper messageMapper;

    public ChatSession getOrCreateSession(String senderId, String receiverId) {
        Optional<ChatSession> existingSession = chatSessionRepository
                .findByParticipant1AndParticipant2OrParticipant2AndParticipant1(
                        senderId, receiverId, senderId, receiverId
                );
        return existingSession.orElseGet(() -> {
            ChatSession newSession = ChatSession.builder()
                    .id(UUID.randomUUID().toString())
                    .participant1(senderId)
                    .participant2(receiverId)
                    .createdAt(Instant.now())
                    .build();
            return chatSessionRepository.save(newSession);
        });
    }

    public MessageResponse save(@NonNull MessageRequest messageRequest) {
        ChatSession chatSession = getOrCreateSession(
                messageRequest.getSenderId(),
                messageRequest.getReceiverId()
        );

        // Gán sessionId cho message
        messageRequest.setSessionId(chatSession.getId());

        // Lưu message
        ChatMessage chatMessage = messageMapper.toMessage(messageRequest);
        chatMessageRepository.save(chatMessage);

        return messageMapper.toMessageResponse(chatMessage);
    }


    public List<MessageResponse> getHistory(String senderId ,String receiverId ) {
        return chatMessageRepository.findChatMessageBySenderIdAndReceiverIdOrReceiverIdAndSenderId(senderId,receiverId,senderId,receiverId)
                .stream()
                .map(messageMapper::toMessageResponse)
                .toList();
    }

    public List<MessageResponse> getHistoryBySessionId(String sessionID) {
        return chatMessageRepository.findChatMessageBySessionId(sessionID)
                .stream()
                .map(messageMapper::toMessageResponse)
                .toList();
    }
}
