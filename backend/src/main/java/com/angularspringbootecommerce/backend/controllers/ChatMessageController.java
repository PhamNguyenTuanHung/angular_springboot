package com.angularspringbootecommerce.backend.controllers;

import com.angularspringbootecommerce.backend.dtos.response.MessageResponse;
import com.angularspringbootecommerce.backend.models.mongo.ChatSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.angularspringbootecommerce.backend.services.ChatMessageService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/chat")
@RequiredArgsConstructor
public class ChatMessageController {

    private final ChatMessageService chatMessageService;

    @GetMapping("/history")
    public List<MessageResponse> getHistory(
            @RequestParam String senderId,
            @RequestParam String receiverId) {
        return chatMessageService.getHistory(senderId, receiverId);
    }

    @GetMapping("/history/{sessionId}")
    public List<MessageResponse> getHistory(@PathVariable String sessionId) {
        return chatMessageService.getHistoryBySessionId(sessionId);
    }

    @GetMapping("/sessions")
    public ChatSession getSessionId(@RequestParam String senderId,
                                    @RequestParam String receiverId) {
        return chatMessageService.getOrCreateSession(senderId,receiverId);
    }
}