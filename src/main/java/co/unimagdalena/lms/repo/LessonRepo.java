package co.unimagdalena.lms.repo;

import co.unimagdalena.lms.model.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repositorio para la entidad Lesson.
 * Proporciona métodos de consulta para gestionar lecciones en el sistema LMS.
 */
@Repository
public interface LessonRepo extends JpaRepository<Lesson, UUID> {

    /**
     * Busca todas las lecciones de un curso específico, ordenadas por índice de orden ascendente.
     * Esto asegura que las lecciones se devuelvan en la secuencia correcta de aprendizaje.
     * @param courseId El ID del curso.
     * @return Lista de lecciones ordenadas por orderIndex ascendente.
     */
    List<Lesson> findByCourseIdOrderByOrderIndexAsc(UUID courseId);

    /**
     * Busca una lección específica por curso e índice de orden.
     * @param courseId El ID del curso.
     * @param orderIndex El índice de orden de la lección.
     * @return Un Optional con la lección encontrada, o vacío si no existe.
     */
    Optional<Lesson> findByCourseIdAndOrderIndex(UUID courseId, Integer orderIndex);
}
