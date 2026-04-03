package co.unimagdalena.lms.service;

import co.unimagdalena.lms.model.Assessment;
import co.unimagdalena.lms.model.Course;
import co.unimagdalena.lms.model.Student;
import co.unimagdalena.lms.repo.AssessmentRepo;
import co.unimagdalena.lms.repo.CourseRepo;
import co.unimagdalena.lms.repo.EnrollmentRepo;
import co.unimagdalena.lms.repo.StudentRepo;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

/**
 * Servicio para la gestión de evaluaciones en el sistema LMS.
 * Valida que el estudiante pueda tomar una evaluación solo si está inscrito en el curso.
 */
@Service
public class AssessmentService {

    private final AssessmentRepo assessmentRepo;
    private final StudentRepo studentRepo;
    private final CourseRepo courseRepo;
    private final EnrollmentRepo enrollmentRepo;

    public AssessmentService(AssessmentRepo assessmentRepo, StudentRepo studentRepo,
                           CourseRepo courseRepo, EnrollmentRepo enrollmentRepo) {
        this.assessmentRepo = assessmentRepo;
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
        this.enrollmentRepo = enrollmentRepo;
    }

    /**
     * Registra una evaluación para un estudiante en un curso.
     * Solo se permite si el estudiante está inscrito en ese curso.
     *
     * @param assessment El objeto Assessment a registrar.
     * @param studentId El ID del estudiante.
     * @param courseId El ID del curso.
     * @return La evaluación registrada.
     * @throws IllegalArgumentException Si el estudiante o curso no existen, o si el estudiante no está inscrito.
     */
    public Assessment submitAssessment(Assessment assessment, UUID studentId, UUID courseId) {
        Student student = validateStudentExists(studentId);
        Course course = validateCourseExists(courseId);

        if (!enrollmentRepo.existsByStudentIdAndCourseId(studentId, courseId)) {
            throw new IllegalArgumentException("El estudiante no está inscrito en el curso correspondiente");
        }

        assessment.setStudent(student);
        assessment.setCourse(course);
        if (assessment.getTakenAt() == null) {
            assessment.setTakenAt(Instant.now());
        }

        Assessment savedAssessment = assessmentRepo.save(assessment);
        return savedAssessment;
    }

    private Student validateStudentExists(UUID studentId) {
        return studentRepo.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado"));
    }

    private Course validateCourseExists(UUID courseId) {
        return courseRepo.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Curso no encontrado"));
    }
}
