package com.healthcare.repository;

import com.healthcare.model.PatientSuiteState;
import com.healthcare.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface PatientSuiteStateRepository extends MongoRepository<PatientSuiteState, String> {

    Optional<PatientSuiteState> findByUser(User user);
}
