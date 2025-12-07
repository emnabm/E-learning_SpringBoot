package tn.elearning.notification_service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import tn.elearning.notification_service.RabbitConfig;
import tn.elearning.notification_service.EnrollmentDto;
import tn.elearning.notification_service.ModuleNotificationDto;

@Component
public class NotificationListener {

    @RabbitListener(queues = RabbitConfig.ENROLLMENT_QUEUE)
    public void handleEnrollmentNotification(EnrollmentDto enrollment) {
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("   NOTIFICATION - Nouvelle inscription");
        System.out.println("   Email: " + enrollment.getStudentEmail());
        System.out.println("   Student ID: " + enrollment.getStudentId());
        System.out.println("   Course ID: " + enrollment.getCourseId());
        System.out.println("   Message: Vous êtes inscrit avec succès au cours !");
        System.out.println("═══════════════════════════════════════════════════════");

        // Ici vous pouvez ajouter l'envoi d'email réel avec JavaMailSender
        sendEmail(enrollment.getStudentEmail(),
                "Inscription confirmée",
                "Vous êtes inscrit au cours ID: " + enrollment.getCourseId());
    }

    @RabbitListener(queues = RabbitConfig.MODULE_QUEUE)
    public void handleModuleNotification(ModuleNotificationDto module) {
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("   NOTIFICATION - Nouveau module ajouté");
        System.out.println("   Cours: " + module.getCourseTitle());
        System.out.println("   Module: " + module.getModuleTitle());
        System.out.println("   Course ID: " + module.getCourseId());
        System.out.println("   Message: Un nouveau module est disponible !");
        System.out.println("═══════════════════════════════════════════════════════");

        // Ici vous pouvez envoyer des notifications à tous les étudiants inscrits
        notifyEnrolledStudents(module.getCourseId(), module.getModuleTitle());
    }

    private void sendEmail(String to, String subject, String body) {
        // Simulation d'envoi d'email
        System.out.println("    Email envoyé à: " + to);
        System.out.println("    Sujet: " + subject);
        System.out.println("    Corps: " + body);
    }

    private void notifyEnrolledStudents(Long courseId, String moduleTitle) {
        // Simulation de notification aux étudiants inscrits
        System.out.println("   Notification envoyée aux étudiants du cours " + courseId);
        System.out.println("   Nouveau module: " + moduleTitle);
    }
}