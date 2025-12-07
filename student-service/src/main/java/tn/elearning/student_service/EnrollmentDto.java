package tn.elearning.student_service;

import java.io.Serializable;

public class EnrollmentDto implements Serializable {
    private Long studentId;
    private Long courseId;
    private String studentEmail;

    public EnrollmentDto() {}

    public EnrollmentDto(Long studentId, Long courseId, String studentEmail) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.studentEmail = studentEmail;
    }

    // Getters et Setters
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }

    public String getStudentEmail() { return studentEmail; }
    public void setStudentEmail(String studentEmail) { this.studentEmail = studentEmail; }
}