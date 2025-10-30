package vn.edu.iuh.fit.iuhpharmacitymanagementaichatbot.chatbot_ai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import vn.edu.iuh.fit.iuhpharmacitymanagementaichatbot.chatbot_ai.dto.ChatRequest;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder builder) {
        chatClient = builder.build();
    }

    public String chat(ChatRequest chatRequest) {
        return chatClient.prompt()
                .user(chatRequest.message())
                .call()
                .content();
    }
}
