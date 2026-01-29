package com.wastepickup.config;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.wastepickup.model.PickupRequest;
import com.wastepickup.model.PickupStatus;
import com.wastepickup.model.Role;
import com.wastepickup.model.User;
import com.wastepickup.model.Vehicle;
import com.wastepickup.model.WasteType;
import com.wastepickup.repository.PickupRequestRepository;
import com.wastepickup.repository.UserRepository;
import com.wastepickup.repository.VehicleRepository;

@Configuration
public class DataTestConfig {

    @Bean
    CommandLineRunner initializeData(UserRepository userRepository,
                                      VehicleRepository vehicleRepository,
                                      PickupRequestRepository pickupRequestRepository) {
        return args -> {
            // Create admin user
            User admin = new User();
            admin.setName("Admin User");
            admin.setEmail("admin@wastepickup.com");
            admin.setPassword(new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder()
                    .encode("admin123"));
            admin.setRole(Role.ROLE_ADMIN);
            admin.setArea("Downtown");
            userRepository.save(admin);

            // Create regular users
            User user1 = new User();
            user1.setName("John Doe");
            user1.setEmail("john@example.com");
            user1.setPassword(new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder()
                    .encode("user123"));
            user1.setRole(Role.ROLE_USER);
            user1.setArea("Downtown");
            userRepository.save(user1);

            User user2 = new User();
            user2.setName("Jane Smith");
            user2.setEmail("jane@example.com");
            user2.setPassword(new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder()
                    .encode("user123"));
            user2.setRole(Role.ROLE_USER);
            user2.setArea("Uptown");
            userRepository.save(user2);

            // Create vehicles
            Vehicle vehicle1 = new Vehicle();
            vehicle1.setVehicleNumber("WP-001");
            vehicle1.setArea("Downtown");
            vehicle1.setAdmin(admin);
            vehicle1.setActive(true);
            vehicleRepository.save(vehicle1);

            Vehicle vehicle2 = new Vehicle();
            vehicle2.setVehicleNumber("WP-002");
            vehicle2.setArea("Downtown");
            vehicle2.setAdmin(admin);
            vehicle2.setActive(true);
            vehicleRepository.save(vehicle2);

            Vehicle vehicle3 = new Vehicle();
            vehicle3.setVehicleNumber("WP-003");
            vehicle3.setArea("Uptown");
            vehicle3.setAdmin(admin);
            vehicle3.setActive(true);
            vehicleRepository.save(vehicle3);

            // Create sample pickup requests
            PickupRequest pickup1 = new PickupRequest();
            pickup1.setUser(user1);
            pickup1.setWasteType(WasteType.PLASTIC);
            pickup1.setPickupDate(LocalDate.now().plusDays(2));
            pickup1.setTimeSlot("09:00-11:00");
            pickup1.setStatus(PickupStatus.REQUESTED);
            pickupRequestRepository.save(pickup1);

            PickupRequest pickup2 = new PickupRequest();
            pickup2.setUser(user2);
            pickup2.setWasteType(WasteType.ELECTRONIC);
            pickup2.setPickupDate(LocalDate.now().plusDays(3));
            pickup2.setTimeSlot("14:00-16:00");
            pickup2.setStatus(PickupStatus.REQUESTED);
            pickupRequestRepository.save(pickup2);

            System.out.println("✅ Test data initialized successfully!");
        };
    }
}
