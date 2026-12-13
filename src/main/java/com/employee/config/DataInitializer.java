package com.employee.config;

import com.employee.model.AppUser;
import com.employee.model.Role;
import com.employee.repository.AppUserRepository;
import com.employee.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AppUserRepository userRepo;
    private final RoleRepository roleRepo;
    private final PasswordEncoder encoder;

    public DataInitializer(AppUserRepository userRepo, RoleRepository roleRepo, PasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.roleRepo = roleRepo;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {
        Role adminRole = roleRepo.findByName("ROLE_ADMIN")
                .orElseGet(() -> roleRepo.save(new Role(null, "ROLE_ADMIN")));
        Role empRole = roleRepo.findByName("ROLE_EMPLOYEE")
                .orElseGet(() -> roleRepo.save(new Role(null, "ROLE_EMPLOYEE")));

        if (userRepo.findByUsername("admin").isEmpty()) {
            AppUser admin = new AppUser();
            admin.setUsername("admin");
            admin.setPassword(encoder.encode("admin123"));
            admin.setEnabled(true);
            admin.setRoles(Set.of(adminRole));
            userRepo.save(admin);
        }

        if (userRepo.findByUsername("employee").isEmpty()) {
            AppUser emp = new AppUser();
            emp.setUsername("employee");
            emp.setPassword(encoder.encode("emp123"));
            emp.setEnabled(true);
            emp.setRoles(Set.of(empRole));
            userRepo.save(emp);
        }
    }
}