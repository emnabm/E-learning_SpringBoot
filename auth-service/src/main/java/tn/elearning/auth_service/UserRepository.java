package tn.elearning.auth_service;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.elearning.auth_service.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}