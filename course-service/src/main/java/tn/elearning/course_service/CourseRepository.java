package tn.elearning.course_service;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import tn.elearning.course_service.Course;

public interface CourseRepository extends ReactiveCrudRepository<Course, Long> {
    Flux<Course> findByInstructor(String instructor);
}