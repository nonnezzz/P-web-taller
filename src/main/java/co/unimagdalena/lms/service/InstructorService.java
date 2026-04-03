package co.unimagdalena.lms.service;

import co.unimagdalena.lms.model.Course;
import co.unimagdalena.lms.model.Instructor;
import co.unimagdalena.lms.model.InstructorProfile;
import co.unimagdalena.lms.repo.CourseRepo;
import co.unimagdalena.lms.repo.InstructorRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * Servicio para la gestión de instructores en el sistema LMS.
 * Maneja la vinculación de perfiles y la obtención de cursos por instructor.
 */
@Service
public class InstructorService {

    private final InstructorRepo instructorRepo;
    private final CourseRepo courseRepo;

    public InstructorService(InstructorRepo instructorRepo, CourseRepo courseRepo) {
        this.instructorRepo = instructorRepo;
        this.courseRepo = courseRepo;
    }

    /**
     * Vincula un perfil de instructor a un instructor existente.
     *
     * @param instructorId El ID del instructor.
     * @param profile El perfil que se asociará al instructor.
     * @return El perfil de instructor vinculado.
     * @throws IllegalArgumentException Si el instructor no existe.
     */
    public InstructorProfile assignProfileToInstructor(UUID instructorId, InstructorProfile profile) {
        Instructor instructor = validateInstructorExists(instructorId);

        profile.setInstructor(instructor);
        instructor.setProfile(profile);

        instructorRepo.save(instructor);
        InstructorProfile savedProfile = profile;
        return savedProfile;
    }

    /**
     * Obtiene todos los cursos dictados por un instructor específico.
     *
     * @param instructorId El ID del instructor.
     * @return Lista de cursos dictados por el instructor.
     * @throws IllegalArgumentException Si el instructor no existe.
     */
    public List<Course> getCoursesByInstructor(UUID instructorId) {
        validateInstructorExists(instructorId);

        List<Course> courses = courseRepo.findByInstructorId(instructorId);
        return courses;
    }

    private Instructor validateInstructorExists(UUID instructorId) {
        return instructorRepo.findById(instructorId)
                .orElseThrow(() -> new IllegalArgumentException("Instructor no encontrado"));
    }
}
