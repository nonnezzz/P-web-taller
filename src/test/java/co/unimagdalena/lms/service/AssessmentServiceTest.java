package co.unimagdalena.lms.service;

import co.unimagdalena.lms.model.Assessment;
import co.unimagdalena.lms.model.Course;
import co.unimagdalena.lms.model.Student;
import co.unimagdalena.lms.repo.AssessmentRepo;
import co.unimagdalena.lms.repo.CourseRepo;
import co.unimagdalena.lms.repo.EnrollmentRepo;
import co.unimagdalena.lms.repo.StudentRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

/**
 * Pruebas unitarias para la clase AssessmentService.
 * Verifica la lógica de negocio relacionada con evaluaciones.
 */
@ExtendWith(MockitoExtension.class)
public class AssessmentServiceTest {

    @Mock
    private AssessmentRepo assessmentRepo;

    @Mock
    private StudentRepo studentRepo;

    @Mock
    private CourseRepo courseRepo;

    @Mock
    private EnrollmentRepo enrollmentRepo;

    @InjectMocks
    private AssessmentService assessmentService;

    /**
     * Prueba el método submitAssessment().
     * Verifica que se registra la evaluación correctamente cuando todo es válido.
     */
    @Test
    public void testSubmitAssessmentSuccess() {
        // Paso 1: Crear estudiante, curso y evaluación mock
        UUID studentId = UUID.randomUUID();
        UUID courseId = UUID.randomUUID();

        Student student = new Student();
        student.setId(studentId);
        student.setFullName("Estudiante Test");
        student.setEmail("test@student.com");

        Course course = new Course();
        course.setId(courseId);
        course.setTitle("Curso Test");

        Assessment assessment = new Assessment();
        assessment.setType("QUIZ");
        assessment.setScore(85);

        Assessment savedAssessment = new Assessment();
        savedAssessment.setType("QUIZ");
        savedAssessment.setScore(85);
        savedAssessment.setStudent(student);
        savedAssessment.setCourse(course);
        savedAssessment.setTakenAt(Instant.now());

        // Paso 2: Mockear el comportamiento de los repos
        when(studentRepo.findById(studentId)).thenReturn(Optional.of(student));
        when(courseRepo.findById(courseId)).thenReturn(Optional.of(course));
        when(enrollmentRepo.existsByStudentIdAndCourseId(studentId, courseId)).thenReturn(true);
        when(assessmentRepo.save(any(Assessment.class))).thenReturn(savedAssessment);

        // Paso 3: Llamar al servicio
        Assessment result = assessmentService.submitAssessment(assessment, studentId, courseId);

        // Paso 4: Verificar que se devuelve la evaluación registrada
        assertThat(result).isNotNull();
        assertThat(result.getType()).isEqualTo("QUIZ");
        assertThat(result.getScore()).isEqualTo(85);
        assertThat(result.getStudent()).isEqualTo(student);
        assertThat(result.getCourse()).isEqualTo(course);
        assertThat(result.getTakenAt()).isNotNull();
    }

    /**
     * Prueba el método submitAssessment() cuando el estudiante no existe.
     * Verifica que lanza IllegalArgumentException.
     */
    @Test
    public void testSubmitAssessmentStudentNotFound() {
        // Paso 1: Crear IDs y evaluación mock
        UUID studentId = UUID.randomUUID();
        UUID courseId = UUID.randomUUID();
        Assessment assessment = new Assessment();

        // Paso 2: Mockear que el estudiante no existe
        when(studentRepo.findById(studentId)).thenReturn(Optional.empty());

        // Paso 3: Llamar al servicio y verificar excepción
        assertThatThrownBy(() -> assessmentService.submitAssessment(assessment, studentId, courseId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Estudiante no encontrado");
    }

    /**
     * Prueba el método submitAssessment() cuando el curso no existe.
     * Verifica que lanza IllegalArgumentException.
     */
    @Test
    public void testSubmitAssessmentCourseNotFound() {
        // Paso 1: Crear IDs, estudiante y evaluación mock
        UUID studentId = UUID.randomUUID();
        UUID courseId = UUID.randomUUID();

        Student student = new Student();
        student.setId(studentId);

        Assessment assessment = new Assessment();

        // Paso 2: Mockear que el estudiante existe pero el curso no
        when(studentRepo.findById(studentId)).thenReturn(Optional.of(student));
        when(courseRepo.findById(courseId)).thenReturn(Optional.empty());

        // Paso 3: Llamar al servicio y verificar excepción
        assertThatThrownBy(() -> assessmentService.submitAssessment(assessment, studentId, courseId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Curso no encontrado");
    }

    /**
     * Prueba el método submitAssessment() cuando el estudiante no está inscrito.
     * Verifica que lanza IllegalArgumentException.
     */
    @Test
    public void testSubmitAssessmentNotEnrolled() {
        // Paso 1: Crear IDs, estudiante, curso y evaluación mock
        UUID studentId = UUID.randomUUID();
        UUID courseId = UUID.randomUUID();

        Student student = new Student();
        student.setId(studentId);

        Course course = new Course();
        course.setId(courseId);

        Assessment assessment = new Assessment();

        // Paso 2: Mockear que existen pero no hay inscripción
        when(studentRepo.findById(studentId)).thenReturn(Optional.of(student));
        when(courseRepo.findById(courseId)).thenReturn(Optional.of(course));
        when(enrollmentRepo.existsByStudentIdAndCourseId(studentId, courseId)).thenReturn(false);

        // Paso 3: Llamar al servicio y verificar excepción
        assertThatThrownBy(() -> assessmentService.submitAssessment(assessment, studentId, courseId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("El estudiante no está inscrito en el curso correspondiente");
    }
}