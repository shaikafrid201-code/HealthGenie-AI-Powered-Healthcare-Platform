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
 * Appointment entity for scheduling
 */
@Document(collection = "appointments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {
    
    @Id
    private String id;
    
    @DBRef
    private User patient;
    
    @DBRef
    private User doctor;
    
    private LocalDateTime appointmentDate;
    
    private AppointmentStatus status;
    
    private String reason;
    
    private String notes;
    
    private String soapNote;
    
    @CreatedDate
    private LocalDateTime createdAt;
    
    public enum AppointmentStatus {
        PENDING,
        CONFIRMED,
        COMPLETED,
        CANCELLED
    }
}
