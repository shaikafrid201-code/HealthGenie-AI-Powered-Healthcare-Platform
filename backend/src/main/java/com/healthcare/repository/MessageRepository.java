package com.healthcare.repository;

import com.healthcare.model.ChatSession;
import com.healthcare.model.Message;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Message entity operations
 */
@Repository
public interface MessageRepository extends MongoRepository<Message, String> {
    
    List<Message> findByChatSessionOrderByCreatedAtAsc(ChatSession chatSession);
    default Long countAllMessages() { return count(); }
    List<Message> findTop20ByRoleOrderByCreatedAtDesc(Message.MessageRole role);
}
