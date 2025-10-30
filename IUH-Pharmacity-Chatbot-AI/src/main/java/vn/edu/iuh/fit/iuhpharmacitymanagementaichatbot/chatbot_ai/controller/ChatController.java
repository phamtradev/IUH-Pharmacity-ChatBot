package vn.edu.iuh.fit.iuhpharmacitymanagementaichatbot.chatbot_ai.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vn.edu.iuh.fit.iuhpharmacitymanagementaichatbot.chatbot_ai.dto.ChatRequest;
import vn.edu.iuh.fit.iuhpharmacitymanagementaichatbot.chatbot_ai.service.ChatService;

@RestController
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/chat")
    private String chat(@RequestBody ChatRequest chatRequest) {
        return this.chatService.chat(chatRequest);
    }
}
