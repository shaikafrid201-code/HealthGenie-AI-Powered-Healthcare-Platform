package com.healthcare.repository;

import com.healthcare.model.HealthProfile;
import com.healthcare.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository for HealthProfile entity operations
 */
@Repository
public interface HealthProfileRepository extends MongoRepository<HealthProfile, String> {
    
    Optional<HealthProfile> findByUser(User user);
}
