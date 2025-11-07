package com.project.backend.chatFlow.entity;

import com.project.backend.chatFlow.enums.Role;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "users")
public class User {
    @Id
    private String userId;
    private String username;
    private String password; // stored as BCrypt hash
    private Role role;     // e.g., USER or ADMIN
}
