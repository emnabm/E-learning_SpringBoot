package tn.elearning.course_service;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("courses")
public class Course {
    @Id
    private Long id;

    private String title;
    private String description;
    private String instructor;
    private Integer duration; // en heures

    public Course() {}

    public Course(String title, String description, String instructor, Integer duration) {
        this.title = title;
        this.description = description;
        this.instructor = instructor;
        this.duration = duration;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }
}