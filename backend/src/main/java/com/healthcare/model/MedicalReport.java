package com.healthcare.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Medical Report entity for uploaded documents
 */
@Document(collection = "medical_reports")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedicalReport {

    @Id
    private String id;

    @JsonIgnore
    @DBRef
    private User user;

    private String fileName;

    private String filePath;

    private String fileType;

    private String extractedText;

    private String aiExplanation;

    private LocalDateTime reportDate;

    @CreatedDate
    private LocalDateTime uploadedAt;
}
