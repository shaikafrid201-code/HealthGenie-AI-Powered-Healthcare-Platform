package com.healthcare.repository;

import com.healthcare.model.Role;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository for Role entity operations
 */
@Repository
public interface RoleRepository extends MongoRepository<Role, String> {
    
    Optional<Role> findByName(Role.RoleName name);
}
