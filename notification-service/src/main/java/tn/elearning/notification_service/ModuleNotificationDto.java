package tn.elearning.notification_service;

import java.io.Serializable;

public class ModuleNotificationDto implements Serializable {
    private Long courseId;
    private String courseTitle;
    private String moduleTitle;

    public ModuleNotificationDto() {}

    public ModuleNotificationDto(Long courseId, String courseTitle, String moduleTitle) {
        this.courseId = courseId;
        this.courseTitle = courseTitle;
        this.moduleTitle = moduleTitle;
    }

    // Getters et Setters
    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }

    public String getCourseTitle() { return courseTitle; }
    public void setCourseTitle(String courseTitle) { this.courseTitle = courseTitle; }

    public String getModuleTitle() { return moduleTitle; }
    public void setModuleTitle(String moduleTitle) { this.moduleTitle = moduleTitle; }
}