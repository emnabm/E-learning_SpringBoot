package tn.elearning.student_service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import tn.elearning.student_service.RabbitConfig;
import tn.elearning.student_service.EnrollmentDto;
import tn.elearning.student_service.Enrollment;
import tn.elearning.student_service.Student;
import tn.elearning.student_service.EnrollmentRepository;
import tn.elearning.student_service.StudentRepository;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return studentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/enroll")
    public ResponseEntity<?> enrollInCourse(@RequestBody EnrollmentDto enrollmentDto,
                                            Authentication authentication) {
        String username = authentication.getName();
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Enrollment enrollment = new Enrollment(
                student.getId(),
                enrollmentDto.getCourseId(),
                "ENROLLED"
        );
        enrollmentRepository.save(enrollment);

        // Publier un message RabbitMQ pour notifier l'inscription
        EnrollmentDto message = new EnrollmentDto();
        message.setStudentId(student.getId());
        message.setCourseId(enrollmentDto.getCourseId());
        message.setStudentEmail(student.getEmail());

        rabbitTemplate.convertAndSend(
                RabbitConfig.EXCHANGE,
                RabbitConfig.ENROLLMENT_KEY,
                message
        );

        return ResponseEntity.ok("Enrollment successful. Notification sent.");
    }

    @GetMapping("/my-enrollments")
    public ResponseEntity<List<Enrollment>> getMyEnrollments(Authentication authentication) {
        String username = authentication.getName();
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        List<Enrollment> enrollments = enrollmentRepository.findByStudentId(student.getId());
        return ResponseEntity.ok(enrollments);
    }
}