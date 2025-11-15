package com.angularspringbootecommerce.backend.controllers;

import com.angularspringbootecommerce.backend.dtos.request.MessageRequest;
import com.angularspringbootecommerce.backend.dtos.response.MessageResponse;
import com.angularspringbootecommerce.backend.services.ChatMessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChatWebSocketController {

    private final ChatMessageService chatMessageService;
    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/chat.send")
    public void sendMessage(@Payload MessageRequest messageRequest) {
        MessageResponse messageResponse =chatMessageService.save(messageRequest);

        if (messageRequest.getSessionId() == null) {
            messagingTemplate.convertAndSendToUser(
                    messageRequest.getSenderId(),
                    "/queue/messages",
                    messageResponse
            );
        }
        messagingTemplate.convertAndSend("/topic/session/" + messageRequest.getSessionId(), messageResponse);
    }
}
