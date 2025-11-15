package com.angularspringbootecommerce.backend.services;

import com.angularspringbootecommerce.backend.models.mongo.ChatMessage;
import com.angularspringbootecommerce.backend.models.mongo.ChatSession;
import com.angularspringbootecommerce.backend.repository.ChatSessionRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.yaml.snakeyaml.events.Event;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
@RequiredArgsConstructor
@Transactional
public class ChatSessionService {
    private ChatSessionRepository chatSessionRepository;

    public ChatSession save(ChatSession chatSession) {
        return chatSessionRepository.save(chatSession);
    }

    public Optional<ChatSession> findChatSessionById(String chatId) {
        return chatSessionRepository.findById(chatId);
    }
}
