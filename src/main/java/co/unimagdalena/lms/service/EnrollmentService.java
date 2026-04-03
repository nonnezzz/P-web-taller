package co.unimagdalena.lms.service;

import co.unimagdalena.lms.model.Course;
import co.unimagdalena.lms.model.Enrollment;
import co.unimagdalena.lms.model.Student;
import co.unimagdalena.lms.repo.CourseRepo;
import co.unimagdalena.lms.repo.EnrollmentRepo;
import co.unimagdalena.lms.repo.StudentRepo;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * Servicio para gestionar las inscripciones de estudiantes en cursos.
 * Maneja la lógica de negocio relacionada con las matriculaciones.
 */
@Service
public class EnrollmentService {

    private final EnrollmentRepo enrollmentRepo;
    private final StudentRepo studentRepo;
    private final CourseRepo courseRepo;

    public EnrollmentService(EnrollmentRepo enrollmentRepo, StudentRepo studentRepo, CourseRepo courseRepo) {
        this.enrollmentRepo = enrollmentRepo;
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
    }

    /**
     * Inscribe a un estudiante en un curso.
     * Regla de negocio: Un estudiante no puede inscribirse dos veces al mismo curso.
     *
     * @param studentId El ID del estudiante.
     * @param courseId El ID del curso.
     * @return La inscripción creada.
     * @throws IllegalArgumentException Si el estudiante o curso no existen, o si ya está inscrito.
     */
    public Enrollment enrollStudent(UUID studentId, UUID courseId) {
        Student student = validateStudentExists(studentId);
        Course course = validateCourseExists(courseId);

        // Verificar que no esté ya inscrito
        if (enrollmentRepo.existsByStudentIdAndCourseId(studentId, courseId)) {
            throw new IllegalArgumentException("El estudiante ya está inscrito en este curso");
        }

        // Crear la nueva inscripción
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setStatus("ENROLLED"); // Estado inicial de la matrícula
        // enrolledAt se establece automáticamente con @CreationTimestamp

        Enrollment savedEnrollment = enrollmentRepo.save(enrollment);
        return savedEnrollment;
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