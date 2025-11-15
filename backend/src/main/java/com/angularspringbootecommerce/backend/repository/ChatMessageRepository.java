package com.angularspringbootecommerce.backend.repository;

import com.angularspringbootecommerce.backend.models.mongo.ChatMessage;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface ChatMessageRepository extends MongoRepository<ChatMessage, String> {
    List<ChatMessage> findChatMessageBySenderIdAndReceiverIdOrReceiverIdAndSenderId(String senderID1, String receiverID1, String senderID2, String receiverID2);

    List<ChatMessage> findChatMessageBySessionId(String sessionId);
}
