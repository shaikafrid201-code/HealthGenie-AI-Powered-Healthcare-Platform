package com.healthcare;

import com.healthcare.model.HealthProfile;
import com.healthcare.model.Role;
import com.healthcare.model.User;
import com.healthcare.repository.HealthProfileRepository;
import com.healthcare.repository.RoleRepository;
import com.healthcare.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

/**
 * Seeds required reference data (roles and test users) on application startup.
 */
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final HealthProfileRepository healthProfileRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.seed-test-users:true}")
    private boolean seedTestUsers;

    @Override
    public void run(String... args) {
        // Create roles
        Role patientRole = createRoleIfNotExists(Role.RoleName.ROLE_PATIENT);
        Role doctorRole = createRoleIfNotExists(Role.RoleName.ROLE_DOCTOR);
        Role adminRole = createRoleIfNotExists(Role.RoleName.ROLE_ADMIN);

        if (seedTestUsers) {
            createTestUserIfNotExists("patient1", "patient@test.com", "password123", "John Patient", patientRole);
            createTestUserIfNotExists("doctor1", "doctor@test.com", "password123", "Dr. Jane Smith", doctorRole);
            createTestUserIfNotExists("admin1", "admin@test.com", "password123", "Admin User", adminRole);
        }
    }

    private Role createRoleIfNotExists(Role.RoleName roleName) {
        Optional<Role> existingRole = roleRepository.findByName(roleName);
        if (existingRole.isEmpty()) {
            Role role = new Role();
            role.setName(roleName);
            return roleRepository.save(role);
        }
        return existingRole.get();
    }

    private void createTestUserIfNotExists(String username, String email, String password, String fullName, Role role) {
        Optional<User> existingUser = userRepository.findByUsername(username);
        if (existingUser.isEmpty()) {
            User user = new User();
            user.setUsername(username);
            user.setEmail(email);
            user.setPassword(passwordEncoder.encode(password));
            user.setFullName(fullName);
            user.setPhoneNumber("555-0000");
            user.setIsActive(true);

            Set<Role> roles = new HashSet<>();
            roles.add(role);
            user.setRoles(roles);

            User savedUser = userRepository.save(user);
            if (role.getName() == Role.RoleName.ROLE_PATIENT) {
                createHealthProfileIfMissing(savedUser);
            }
        } else if (role.getName() == Role.RoleName.ROLE_PATIENT) {
            createHealthProfileIfMissing(existingUser.get());
        }
    }

    private void createHealthProfileIfMissing(User user) {
        if (healthProfileRepository.findByUser(user).isEmpty()) {
            HealthProfile profile = new HealthProfile();
            profile.setUser(user);
            healthProfileRepository.save(profile);
        }
    }
}
