package com.project.backend.chatFlow.dto;

import lombok.Data;

@Data
public class AuthRequest {
    private String username;
    private String password;
}
