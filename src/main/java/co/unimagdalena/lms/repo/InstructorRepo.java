package co.unimagdalena.lms.repo;

import co.unimagdalena.lms.model.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.UUID;

/**
 * Repositorio para la entidad Instructor.
 * Proporciona métodos de consulta para gestionar instructores en el sistema LMS.
 */
@Repository
public interface InstructorRepo extends JpaRepository<Instructor, UUID> {

    /**
     * Busca un instructor por su correo electrónico único.
     * @param email El correo electrónico del instructor.
     * @return Un Optional con el instructor encontrado, o vacío si no existe.
     */
    Optional<Instructor> findByEmail(String email);

    /**
     * Busca un instructor por su nombre completo.
     * @param fullName El nombre completo del instructor.
     * @return Un Optional con el instructor encontrado, o vacío si no existe.
     */
    Optional<Instructor> findByFullName(String fullName);
}