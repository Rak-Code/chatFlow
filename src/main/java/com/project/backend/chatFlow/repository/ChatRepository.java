package com.project.backend.chatFlow.repository;

import com.project.backend.chatFlow.entity.Chat;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ChatRepository extends MongoRepository<Chat, String> {
}
