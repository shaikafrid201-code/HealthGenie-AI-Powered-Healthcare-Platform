-- H2 Data Initialization Script
-- This script creates test data for the healthcare application

MERGE INTO roles KEY(id) VALUES
(1, 'ROLE_PATIENT'),
(2, 'ROLE_DOCTOR'),
(3, 'ROLE_ADMIN');

-- Insert test users (password: password123)
MERGE INTO users KEY(id) VALUES
(1, 'patient1', 'patient@test.com', '$2a$10$slYQmyNdGzin7olVN3p5.OPST9/PgBkqquzi.Ss7KIUgO2t0jKMm2', 'John Patient', '555-0001', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 'doctor1', 'doctor@test.com', '$2a$10$slYQmyNdGzin7olVN3p5.OPST9/PgBkqquzi.Ss7KIUgO2t0jKMm2', 'Dr. Jane Smith', '555-0002', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, 'admin1', 'admin@test.com', '$2a$10$slYQmyNdGzin7olVN3p5.OPST9/PgBkqquzi.Ss7KIUgO2t0jKMm2', 'Admin User', '555-0003', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Assign roles to users
MERGE INTO user_roles KEY(user_id, role_id) VALUES
(1, 1),
(2, 2),
(3, 3);

-- Sample doctors for location-aware recommendations
MERGE INTO doctors KEY(id) VALUES
(1, 'Hyderabad General Hospital', 'General Physician', 17.385044, 78.486671, TRUE),
(2, 'City Heart Care', 'Cardiologist', 17.400000, 78.480000, TRUE),
(3, 'Green Valley Multispeciality', 'Dermatologist', 17.370000, 78.500000, TRUE);
