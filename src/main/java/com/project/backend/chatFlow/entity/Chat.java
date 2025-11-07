package com.project.backend.chatFlow.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "chats")
public class Chat {

    @Id
    private String id;
    private String userId;
    private String prompt;
    private String response;
    private LocalDateTime createdAt;
}
