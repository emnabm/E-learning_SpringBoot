package tn.elearning.student_service;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.elearning.student_service.Enrollment;
import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByStudentId(Long studentId);
    List<Enrollment> findByCourseId(Long courseId);
}