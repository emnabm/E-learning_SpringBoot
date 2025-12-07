package tn.elearning.course_service;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import tn.elearning.course_service.Module;

public interface ModuleRepository extends ReactiveCrudRepository<Module, Long> {
    Flux<Module> findByCourseId(Long courseId);
}