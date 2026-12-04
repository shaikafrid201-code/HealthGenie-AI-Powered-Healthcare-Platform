package com.healthcare.repository;

import com.healthcare.model.ChatSession;
import com.healthcare.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for ChatSession entity operations
 */
@Repository
public interface ChatSessionRepository extends MongoRepository<ChatSession, String> {

    List<ChatSession> findByUserOrderByCreatedAtDesc(User user);

    List<ChatSession> findByUserAndIsActiveOrderByLastMessageAtDesc(User user, Boolean isActive);

    Long countByUser(User user);
    Long countByIsEmergencyTrue();
    default Long countEmergencySessions() { return countByIsEmergencyTrue(); }
    List<ChatSession> findAllByOrderByLastMessageAtDesc();
    default List<ChatSession> findAllOrderByLastMessageAtDesc() { return findAllByOrderByLastMessageAtDesc(); }
}
