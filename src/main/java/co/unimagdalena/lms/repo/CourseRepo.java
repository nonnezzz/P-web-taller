package co.unimagdalena.lms.repo;

import co.unimagdalena.lms.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repositorio para la entidad Course.
 * Proporciona métodos de consulta para gestionar cursos en el sistema LMS.
 */
@Repository
public interface CourseRepo extends JpaRepository<Course, UUID> {

    /**
     * Busca un curso por su título.
     * @param title El título del curso a buscar.
     * @return Un Optional con el curso encontrado, o vacío si no existe.
     */
    Optional<Course> findByTitle(String title);

    /**
     * Busca todos los cursos impartidos por un instructor específico.
     * @param instructorId El ID del instructor.
     * @return Lista de cursos del instructor.
     */
    List<Course> findByInstructorId(UUID instructorId);

    /**
     * Busca todos los cursos con un estado específico.
     * @param status El estado del curso (ej: ACTIVE, INACTIVE).
     * @return Lista de cursos con el estado especificado.
     */
    List<Course> findByStatus(String status);
}