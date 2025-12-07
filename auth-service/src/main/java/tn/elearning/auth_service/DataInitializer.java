package tn.elearning.auth_service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tn.elearning.auth_service.User;
import tn.elearning.auth_service.UserRepository;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initAuthData(UserRepository userRepository) {
        return args -> {
            userRepository.saveAll(List.of(
                    new User("admin", "admin123", "ADMIN"),
                    new User("student1", "pass123", "STUDENT"),
                    new User("instructor1", "pass123", "INSTRUCTOR")
            ));
            System.out.println("Users initialized");
        };
    }
}