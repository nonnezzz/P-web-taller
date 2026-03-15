package co.unimagdalena.lms.repo;

import co.unimagdalena.lms.model.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repositorio para la entidad Enrollment.
 * Proporciona métodos de consulta para gestionar matriculaciones en el sistema LMS.
 */
@Repository
public interface EnrollmentRepo extends JpaRepository<Enrollment, UUID> {

    /**
     * Busca todas las matriculaciones de un estudiante específico.
     * @param studentId El ID del estudiante.
     * @return Lista de matriculaciones del estudiante.
     */
    List<Enrollment> findByStudentId(UUID studentId);

    /**
     * Busca todas las matriculaciones de un curso específico.
     * @param courseId El ID del curso.
     * @return Lista de matriculaciones del curso.
     */
    List<Enrollment> findByCourseId(UUID courseId);

    /**
     * Busca una matrícula específica de un estudiante en un curso.
     * @param studentId El ID del estudiante.
     * @param courseId El ID del curso.
     * @return Un Optional con la matrícula encontrada, o vacío si no existe.
     */
    Optional<Enrollment> findByStudentIdAndCourseId(UUID studentId, UUID courseId);

    /**
     * Verifica si existe una matrícula para un estudiante en un curso específico.
     * @param studentId El ID del estudiante.
     * @param courseId El ID del curso.
     * @return true si existe la matrícula, false en caso contrario.
     */
    boolean existsByStudentIdAndCourseId(UUID studentId, UUID courseId);
}