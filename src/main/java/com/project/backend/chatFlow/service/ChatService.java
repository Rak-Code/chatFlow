package com.project.backend.chatFlow.service;

import com.project.backend.chatFlow.dto.ChatRequest;
import com.project.backend.chatFlow.dto.ChatResponse;
import com.project.backend.chatFlow.entity.Chat;
import com.project.backend.chatFlow.integration.GroqClient;
import com.project.backend.chatFlow.repository.ChatRepository;
import com.project.backend.chatFlow.util.TextCleaner;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class ChatService {

    private final GroqClient groqClient;
    private final ChatRepository chatRepository;

    public ChatService(GroqClient groqClient, ChatRepository chatRepository) {
        this.groqClient = groqClient;
        this.chatRepository = chatRepository;
    }

    public ChatResponse processChat(ChatRequest request) {
        String responseText = groqClient.getChatResponse(request.getPrompt());

        // 🧼 Clean Markdown before saving
        String cleanedResponse = TextCleaner.cleanMarkdown(responseText);

        // ✅ Build the response DTO with clean text
        ChatResponse response = new ChatResponse();
        response.setResponse(cleanedResponse);

        // ✅ Save the conversation in MongoDB
        Chat chat = Chat.builder()
                .prompt(request.getPrompt())
                .response(cleanedResponse)
                .createdAt(LocalDateTime.now())
                .build();

        chatRepository.save(chat);

        return response;
    }
}
