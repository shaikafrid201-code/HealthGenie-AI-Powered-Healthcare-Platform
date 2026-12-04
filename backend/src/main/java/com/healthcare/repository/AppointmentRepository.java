package com.healthcare.repository;

import com.healthcare.model.Appointment;
import com.healthcare.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Appointment entity operations
 */
@Repository
public interface AppointmentRepository extends MongoRepository<Appointment, String> {
    
    List<Appointment> findByPatientOrderByAppointmentDateDesc(User patient);
    
    List<Appointment> findByDoctorOrderByAppointmentDateDesc(User doctor);
    default Long countAllAppointments() { return count(); }
    Long countByStatus(Appointment.AppointmentStatus status);
    default Long countPendingAppointments() { return countByStatus(Appointment.AppointmentStatus.PENDING); }
}
