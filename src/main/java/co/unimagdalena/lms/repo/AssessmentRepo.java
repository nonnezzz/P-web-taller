package co.unimagdalena.lms.repo;

import co.unimagdalena.lms.model.Assessment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repositorio para la entidad Assessment.
 * Proporciona métodos de consulta para gestionar evaluaciones en el sistema LMS.
 */
@Repository
public interface AssessmentRepo extends JpaRepository<Assessment, UUID> {

    /**
     * Busca todas las evaluaciones de un estudiante específico.
     * @param studentId El ID del estudiante.
     * @return Lista de evaluaciones del estudiante.
     */
    List<Assessment> findByStudentId(UUID studentId);

    /**
     * Busca todas las evaluaciones de un curso específico.
     * @param courseId El ID del curso.
     * @return Lista de evaluaciones del curso.
     */
    List<Assessment> findByCourseId(UUID courseId);

    /**
     * Busca una evaluación específica de un estudiante en un curso.
     * @param studentId El ID del estudiante.
     * @param courseId El ID del curso.
     * @return Un Optional con la evaluación encontrada, o vacío si no existe.
     */
    Optional<Assessment> findByStudentIdAndCourseId(UUID studentId, UUID courseId);

    /**
     * Busca todas las evaluaciones de un tipo específico.
     * @param type El tipo de evaluación (ej: QUIZ, EXAM).
     * @return Lista de evaluaciones del tipo especificado.
     */
    List<Assessment> findByType(String type);
}