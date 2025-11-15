package com.angularspringbootecommerce.backend.models.mongo;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
@Document(collection = "chat_messages")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatMessage {
    @Id
    String id;
    String sessionId;
    String senderId;
    String receiverId;
    String content;
    Instant timeSent;
}
