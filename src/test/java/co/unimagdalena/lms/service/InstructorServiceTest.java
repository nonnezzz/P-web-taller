package co.unimagdalena.lms.service;

import co.unimagdalena.lms.model.Course;
import co.unimagdalena.lms.model.Instructor;
import co.unimagdalena.lms.model.InstructorProfile;
import co.unimagdalena.lms.repo.CourseRepo;
import co.unimagdalena.lms.repo.InstructorRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

/**
 * Pruebas unitarias para la clase InstructorService.
 * Verifica la lógica de negocio relacionada con instructores.
 */
@ExtendWith(MockitoExtension.class)
public class InstructorServiceTest {

    @Mock
    private InstructorRepo instructorRepo;

    @Mock
    private CourseRepo courseRepo;

    @InjectMocks
    private InstructorService instructorService;

    /**
     * Prueba el método assignProfileToInstructor().
     * Verifica que se vincula el perfil correctamente cuando el instructor existe.
     */
    @Test
    public void testAssignProfileToInstructorSuccess() {
        // Paso 1: Crear instructor y perfil mock
        UUID instructorId = UUID.randomUUID();

        Instructor instructor = new Instructor();
        instructor.setId(instructorId);
        instructor.setFullName("Instructor Test");
        instructor.setEmail("test@instructor.com");

        InstructorProfile profile = new InstructorProfile();
        profile.setPhone("123456789");
        profile.setBio("Bio del instructor");

        // Paso 2: Mockear el comportamiento de los repos
        when(instructorRepo.findById(instructorId)).thenReturn(Optional.of(instructor));
        when(instructorRepo.save(any(Instructor.class))).thenReturn(instructor);

        // Paso 3: Llamar al servicio
        InstructorProfile result = instructorService.assignProfileToInstructor(instructorId, profile);

        // Paso 4: Verificar que se devuelve el perfil vinculado
        assertThat(result).isNotNull();
        assertThat(result.getPhone()).isEqualTo("123456789");
        assertThat(result.getBio()).isEqualTo("Bio del instructor");
        assertThat(result.getInstructor()).isEqualTo(instructor);
    }

    /**
     * Prueba el método assignProfileToInstructor() cuando el instructor no existe.
     * Verifica que lanza IllegalArgumentException.
     */
    @Test
    public void testAssignProfileToInstructorNotFound() {
        // Paso 1: Crear ID de instructor y perfil mock
        UUID instructorId = UUID.randomUUID();
        InstructorProfile profile = new InstructorProfile();

        // Paso 2: Mockear que el instructor no existe
        when(instructorRepo.findById(instructorId)).thenReturn(Optional.empty());

        // Paso 3: Llamar al servicio y verificar excepción
        assertThatThrownBy(() -> instructorService.assignProfileToInstructor(instructorId, profile))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Instructor no encontrado");
    }

    /**
     * Prueba el método getCoursesByInstructor().
     * Verifica que devuelve los cursos del instructor cuando existe.
     */
    @Test
    public void testGetCoursesByInstructorSuccess() {
        // Paso 1: Crear instructor y cursos mock
        UUID instructorId = UUID.randomUUID();

        Instructor instructor = new Instructor();
        instructor.setId(instructorId);

        Course course1 = new Course();
        course1.setTitle("Curso 1");

        Course course2 = new Course();
        course2.setTitle("Curso 2");

        List<Course> courses = Arrays.asList(course1, course2);

        // Paso 2: Mockear el comportamiento de los repos
        when(instructorRepo.findById(instructorId)).thenReturn(Optional.of(instructor));
        when(courseRepo.findByInstructorId(instructorId)).thenReturn(courses);

        // Paso 3: Llamar al servicio
        List<Course> result = instructorService.getCoursesByInstructor(instructorId);

        // Paso 4: Verificar que devuelve los cursos
        assertThat(result).hasSize(2);
        assertThat(result.get(0).getTitle()).isEqualTo("Curso 1");
        assertThat(result.get(1).getTitle()).isEqualTo("Curso 2");
    }

    /**
     * Prueba el método getCoursesByInstructor() cuando el instructor no existe.
     * Verifica que lanza IllegalArgumentException.
     */
    @Test
    public void testGetCoursesByInstructorNotFound() {
        // Paso 1: Crear ID de instructor mock
        UUID instructorId = UUID.randomUUID();

        // Paso 2: Mockear que el instructor no existe
        when(instructorRepo.findById(instructorId)).thenReturn(Optional.empty());

        // Paso 3: Llamar al servicio y verificar excepción
        assertThatThrownBy(() -> instructorService.getCoursesByInstructor(instructorId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Instructor no encontrado");
    }
}