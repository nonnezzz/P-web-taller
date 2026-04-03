package co.unimagdalena.lms.service;

import co.unimagdalena.lms.model.Course;
import co.unimagdalena.lms.model.Enrollment;
import co.unimagdalena.lms.model.Student;
import co.unimagdalena.lms.repo.CourseRepo;
import co.unimagdalena.lms.repo.EnrollmentRepo;
import co.unimagdalena.lms.repo.StudentRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

/**
 * Pruebas unitarias para la clase EnrollmentService.
 * Verifica la lógica de negocio relacionada con las inscripciones.
 */
@ExtendWith(MockitoExtension.class)
public class EnrollmentServiceTest {

    @Mock
    private StudentRepo studentRepo;

    @Mock
    private CourseRepo courseRepo;

    @Mock
    private EnrollmentRepo enrollmentRepo;

    @InjectMocks
    private EnrollmentService enrollmentService;

    /**
     * Prueba el método enrollStudent() en caso exitoso.
     * Verifica que se crea la inscripción cuando el estudiante y curso existen y no hay inscripción previa.
     */
    @Test
    public void testEnrollStudentSuccess() {
        // Paso 1: Crear estudiantes y cursos mock
        UUID studentId = UUID.randomUUID();
        UUID courseId = UUID.randomUUID();

        Student student = new Student();
        student.setId(studentId);
        student.setFullName("Estudiante Test");
        student.setEmail("test@example.com");

        Course course = new Course();
        course.setId(courseId);
        course.setTitle("Curso Test");

        Enrollment savedEnrollment = new Enrollment();
        savedEnrollment.setStudent(student);
        savedEnrollment.setCourse(course);
        savedEnrollment.setStatus("ENROLLED");

        // Paso 2: Mockear el comportamiento de los repos
        when(studentRepo.findById(studentId)).thenReturn(Optional.of(student));
        when(courseRepo.findById(courseId)).thenReturn(Optional.of(course));
        when(enrollmentRepo.existsByStudentIdAndCourseId(studentId, courseId)).thenReturn(false);
        when(enrollmentRepo.save(any(Enrollment.class))).thenReturn(savedEnrollment);

        // Paso 3: Llamar al servicio
        Enrollment result = enrollmentService.enrollStudent(studentId, courseId);

        // Paso 4: Verificar que se devuelve la inscripción creada
        assertThat(result).isNotNull();
        assertThat(result.getStudent()).isEqualTo(student);
        assertThat(result.getCourse()).isEqualTo(course);
        assertThat(result.getStatus()).isEqualTo("ENROLLED");
    }

    /**
     * Prueba el método enrollStudent() cuando el estudiante no existe.
     * Verifica que lanza IllegalArgumentException.
     */
    @Test
    public void testEnrollStudentStudentNotFound() {
        // Paso 1: Crear IDs mock
        UUID studentId = UUID.randomUUID();
        UUID courseId = UUID.randomUUID();

        // Paso 2: Mockear que el estudiante no existe
        when(studentRepo.findById(studentId)).thenReturn(Optional.empty());

        // Paso 3: Llamar al servicio y verificar excepción
        assertThatThrownBy(() -> enrollmentService.enrollStudent(studentId, courseId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Estudiante no encontrado");
    }

    /**
     * Prueba el método enrollStudent() cuando el curso no existe.
     * Verifica que lanza IllegalArgumentException.
     */
    @Test
    public void testEnrollStudentCourseNotFound() {
        // Paso 1: Crear IDs y estudiante mock
        UUID studentId = UUID.randomUUID();
        UUID courseId = UUID.randomUUID();

        Student student = new Student();
        student.setId(studentId);

        // Paso 2: Mockear que el estudiante existe pero el curso no
        when(studentRepo.findById(studentId)).thenReturn(Optional.of(student));
        when(courseRepo.findById(courseId)).thenReturn(Optional.empty());

        // Paso 3: Llamar al servicio y verificar excepción
        assertThatThrownBy(() -> enrollmentService.enrollStudent(studentId, courseId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Curso no encontrado");
    }

    /**
     * Prueba el método enrollStudent() cuando el estudiante ya está inscrito.
     * Verifica que lanza IllegalArgumentException.
     */
    @Test
    public void testEnrollStudentAlreadyEnrolled() {
        // Paso 1: Crear IDs, estudiante y curso mock
        UUID studentId = UUID.randomUUID();
        UUID courseId = UUID.randomUUID();

        Student student = new Student();
        student.setId(studentId);

        Course course = new Course();
        course.setId(courseId);

        // Paso 2: Mockear que existen pero ya hay inscripción
        when(studentRepo.findById(studentId)).thenReturn(Optional.of(student));
        when(courseRepo.findById(courseId)).thenReturn(Optional.of(course));
        when(enrollmentRepo.existsByStudentIdAndCourseId(studentId, courseId)).thenReturn(true);

        // Paso 3: Llamar al servicio y verificar excepción
        assertThatThrownBy(() -> enrollmentService.enrollStudent(studentId, courseId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("El estudiante ya está inscrito en este curso");
    }
}