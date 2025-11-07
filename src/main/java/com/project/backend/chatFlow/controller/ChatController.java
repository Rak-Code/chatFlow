package com.project.backend.chatFlow.controller;

import com.project.backend.chatFlow.dto.ChatRequest;
import com.project.backend.chatFlow.dto.ChatResponse;
import com.project.backend.chatFlow.service.ChatService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ChatResponse chat(@RequestBody ChatRequest request) {
        System.out.println("✅ Chat endpoint reached for user!");
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        System.out.println("🔐 Current authentication: " + auth);
        if (auth != null) {
            System.out.println("Authorities at controller: " + auth.getAuthorities());
        }
        return chatService.processChat(request);
    }

    @GetMapping("/test")
    public String test() {
        return "Public ok";
    }
}
