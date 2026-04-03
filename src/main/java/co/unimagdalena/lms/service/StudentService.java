package co.unimagdalena.lms.service;

import co.unimagdalena.lms.model.Student;
import co.unimagdalena.lms.repo.EnrollmentRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para la gestión de estudiantes en el sistema LMS.
 * Proporciona lógica de negocio relacionada con estudiantes y sus matriculaciones.
 */
@Service
public class StudentService {

    private final EnrollmentRepo enrollmentRepo;

    public StudentService(EnrollmentRepo enrollmentRepo) {
        this.enrollmentRepo = enrollmentRepo;
    }

    /**
     * Devuelve una lista de estudiantes que están suscritos (matriculados) en al menos un curso.
     * Un estudiante se considera suscrito si tiene al menos una matrícula (Enrollment).
     *
     * @return Lista de estudiantes suscritos.
     */
    public List<Student> getSubscribedStudents() {
        // Obtener todos los enrollments
        var enrollments = enrollmentRepo.findAll();

        // Extraer estudiantes únicos de los enrollments
        var subscribedStudents = enrollments.stream()
                .map(enrollment -> enrollment.getStudent())
                .distinct()
                .collect(Collectors.toList());

        return subscribedStudents;
    }
}