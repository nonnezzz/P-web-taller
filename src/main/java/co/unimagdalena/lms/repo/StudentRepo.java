package co.unimagdalena.lms.repo;

import co.unimagdalena.lms.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.UUID;

/**
 * Repositorio para la entidad Student.
 * Proporciona métodos de consulta para gestionar estudiantes en el sistema LMS.
 */
@Repository
public interface StudentRepo extends JpaRepository<Student, UUID> {

    /**
     * Busca un estudiante por su correo electrónico único.
     * @param email El correo electrónico del estudiante.
     * @return Un Optional con el estudiante encontrado, o vacío si no existe.
     */
    Optional<Student> findByEmail(String email);

    /**
     * Busca un estudiante por su nombre completo.
     * @param fullName El nombre completo del estudiante.
     * @return Un Optional con el estudiante encontrado, o vacío si no existe.
     */
    Optional<Student> findByFullName(String fullName);
}