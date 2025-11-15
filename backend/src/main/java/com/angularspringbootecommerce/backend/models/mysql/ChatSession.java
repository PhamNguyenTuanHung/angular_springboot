package com.angularspringbootecommerce.backend.models.mysql;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Entity
@Table(name = "chat_sessions")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatSession {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long adminId;
    private Instant createdAt = Instant.now();
}
