package tn.elearning.student_service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tn.elearning.student_service.Student;
import tn.elearning.student_service.StudentRepository;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initStudentData(StudentRepository studentRepository) {
        return args -> {
            studentRepository.saveAll(List.of(
                    new Student("Alice Johnson", "alice@mail.com", "student1"),
                    new Student("Bob Smith", "bob@mail.com", "student2")
            ));
            System.out.println("Students initialized");
        };
    }
}