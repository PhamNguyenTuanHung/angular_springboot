package com.angularspringbootecommerce.backend.repository;

import com.angularspringbootecommerce.backend.models.mongo.ChatSession;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;


public interface ChatSessionRepository extends MongoRepository<ChatSession, String> {
    Optional<ChatSession> findByParticipant1AndParticipant2OrParticipant2AndParticipant1(
            String p1, String p2, String p3, String p4);}