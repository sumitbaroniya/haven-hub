package com.dailycodework.lakesidehotel.config;

import com.dailycodework.lakesidehotel.model.Role;
import com.dailycodework.lakesidehotel.repository.RoleRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer {

    private final RoleRepository roleRepository;

    @PostConstruct
    public void init() {
        if (!roleRepository.existsByName("ROLE_USER")) {
            Role userRole = new Role("ROLE_USER");
            roleRepository.save(userRole);
            System.out.println("Created default ROLE_USER");
        }
        if (!roleRepository.existsByName("ROLE_ADMIN")) {
            Role adminRole = new Role("ROLE_ADMIN");
            roleRepository.save(adminRole);
            System.out.println("Created default ROLE_ADMIN");
        }
    }
}
