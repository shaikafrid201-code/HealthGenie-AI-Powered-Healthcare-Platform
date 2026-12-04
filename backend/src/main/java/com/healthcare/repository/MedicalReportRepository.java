package com.healthcare.repository;

import com.healthcare.model.MedicalReport;
import com.healthcare.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for MedicalReport entity operations
 */
@Repository
public interface MedicalReportRepository extends MongoRepository<MedicalReport, String> {
    
    List<MedicalReport> findByUserOrderByUploadedAtDesc(User user);
}
