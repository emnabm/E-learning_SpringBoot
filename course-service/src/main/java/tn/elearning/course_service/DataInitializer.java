package tn.elearning.course_service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Flux;
import tn.elearning.course_service.Course;
import tn.elearning.course_service.Module;
import tn.elearning.course_service.CourseRepository;
import tn.elearning.course_service.ModuleRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initCourseData(CourseRepository courseRepository,
                                     ModuleRepository moduleRepository) {
        return args -> {
            // Attendre un peu pour que le schema soit créé
            Thread.sleep(1000);

            // Créer des cours
            Flux<Course> courses = Flux.just(
                    new Course("Spring Boot Microservices",
                            "Learn to build microservices with Spring Boot",
                            "instructor1", 40),
                    new Course("React for Beginners",
                            "Master React from scratch",
                            "instructor1", 30),
                    new Course("Docker & Kubernetes",
                            "Container orchestration mastery",
                            "instructor2", 25)
            ).flatMap(courseRepository::save);

            courses.thenMany(
                    courseRepository.findAll()
                            .flatMap(course -> {
                                if (course.getId() == 1L) {
                                    return Flux.just(
                                            new Module(1L, "Introduction to Microservices",
                                                    "Overview of microservices architecture", 1),
                                            new Module(1L, "Setting up Spring Boot",
                                                    "Creating your first Spring Boot project", 2)
                                    ).flatMap(moduleRepository::save);
                                }
                                return Flux.empty();
                            })
            ).subscribe(
                    module -> {},
                    error -> System.err.println("Error initializing data: " + error.getMessage()),
                    () -> System.out.println("Courses and Modules initialized (WebFlux)")
            );
        };
    }
}