package co.unimagdalena.lms.repo;

import co.unimagdalena.lms.model.InstructorProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.UUID;

/**
 * Repositorio para la entidad InstructorProfile.
 * Proporciona métodos de consulta para gestionar perfiles de instructores en el sistema LMS.
 */
@Repository
public interface InstructorProfileRepo extends JpaRepository<InstructorProfile, UUID> {

    /**
     * Busca el perfil de un instructor por su ID.
     * @param instructorId El ID del instructor.
     * @return Un Optional con el perfil encontrado, o vacío si no existe.
     */
    Optional<InstructorProfile> findByInstructorId(UUID instructorId);

    /**
     * Busca un perfil de instructor por número de teléfono.
     * @param phone El número de teléfono del instructor.
     * @return Un Optional con el perfil encontrado, o vacío si no existe.
     */
    Optional<InstructorProfile> findByPhone(String phone);
}