package tn.elearning.course_service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import tn.elearning.course_service.RabbitConfig;
import tn.elearning.course_service.ModuleNotificationDto;
import tn.elearning.course_service.Course;
import tn.elearning.course_service.Module;
import tn.elearning.course_service.CourseRepository;
import tn.elearning.course_service.ModuleRepository;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private ModuleRepository moduleRepository;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @GetMapping
    public Flux<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Course> getCourseById(@PathVariable Long id) {
        return courseRepository.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Course> createCourse(@RequestBody Course course, ServerWebExchange exchange) {
        String role = (String) exchange.getAttributes().get("role");

        if (!"INSTRUCTOR".equals(role) && !"ADMIN".equals(role)) {
            return Mono.error(new RuntimeException("Access denied"));
        }

        return courseRepository.save(course);
    }

    @GetMapping("/{courseId}/modules")
    public Flux<Module> getModulesByCourse(@PathVariable Long courseId) {
        return moduleRepository.findByCourseId(courseId);
    }

    @PostMapping("/{courseId}/modules")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Module> addModule(@PathVariable Long courseId,
                                  @RequestBody Module module,
                                  ServerWebExchange exchange) {
        String role = (String) exchange.getAttributes().get("role");

        if (!"INSTRUCTOR".equals(role) && !"ADMIN".equals(role)) {
            return Mono.error(new RuntimeException("Access denied"));
        }

        module.setCourseId(courseId);

        return courseRepository.findById(courseId)
                .flatMap(course -> {
                    return moduleRepository.save(module)
                            .doOnSuccess(savedModule -> {
                                // Publier notification RabbitMQ de façon asynchrone
                                ModuleNotificationDto notification = new ModuleNotificationDto(
                                        courseId,
                                        course.getTitle(),
                                        savedModule.getTitle()
                                );

                                rabbitTemplate.convertAndSend(
                                        RabbitConfig.EXCHANGE,
                                        RabbitConfig.MODULE_KEY,
                                        notification
                                );
                            });
                })
                .switchIfEmpty(Mono.error(new RuntimeException("Course not found")));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteCourse(@PathVariable Long id, ServerWebExchange exchange) {
        String role = (String) exchange.getAttributes().get("role");

        if (!"ADMIN".equals(role)) {
            return Mono.error(new RuntimeException("Access denied"));
        }

        return courseRepository.deleteById(id);
    }
}