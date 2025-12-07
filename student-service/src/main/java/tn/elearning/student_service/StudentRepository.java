package tn.elearning.student_service;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.elearning.student_service.Student;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByUsername(String username);
}
