package com.healthcare.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Chat Session entity representing a conversation
 */
@Document(collection = "chat_sessions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatSession {
    
    @Id
    private String id;
    
    @DBRef
    private User user;
    
    private String title;
    
    private Boolean isEmergency = false;
    
    private Boolean isActive = true;
    
    @CreatedDate
    private LocalDateTime createdAt;
    
    private LocalDateTime lastMessageAt;
}
