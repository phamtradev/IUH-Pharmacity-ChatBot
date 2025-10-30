package vn.edu.iuh.fit.iuhpharmacitymanagementaichatbot.chatbot_ai.service;

import org.apache.catalina.User;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;
import vn.edu.iuh.fit.iuhpharmacitymanagementaichatbot.chatbot_ai.dto.ChatRequest;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder builder) {
        chatClient = builder.build();
    }

    public String chat(ChatRequest chatRequest) {
        SystemMessage systemMessage = new SystemMessage("Bạn là IUH Pharmacity Bot," +
                " bạn hỗ trợ người dùng về việc sử dụng phần mềm bán thuốc IUH Pharmacity Management");
        UserMessage userMessage = new UserMessage(chatRequest.message());

        Prompt prompt = new Prompt(systemMessage, userMessage);

        return chatClient
                .prompt(prompt)
                .call()
                .content();
    }
}
