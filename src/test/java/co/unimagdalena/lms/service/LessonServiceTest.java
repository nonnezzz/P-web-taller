package co.unimagdalena.lms.service;

import co.unimagdalena.lms.model.Course;
import co.unimagdalena.lms.model.Lesson;
import co.unimagdalena.lms.repo.CourseRepo;
import co.unimagdalena.lms.repo.LessonRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

/**
 * Pruebas unitarias para la clase LessonService.
 * Verifica la lógica de negocio relacionada con las lecciones.
 */
@ExtendWith(MockitoExtension.class)
public class LessonServiceTest {

    @Mock
    private LessonRepo lessonRepo;

    @Mock
    private CourseRepo courseRepo;

    @InjectMocks
    private LessonService lessonService;

    /**
     * Prueba el método getLessonsByCourse().
     * Verifica que devuelve las lecciones ordenadas por orderIndex cuando el curso existe.
     */
    @Test
    public void testGetLessonsByCourse() {
        // Paso 1: Crear curso y lecciones mock
        UUID courseId = UUID.randomUUID();

        Course course = new Course();
        course.setId(courseId);
        course.setTitle("Curso Test");

        Lesson lesson1 = new Lesson();
        lesson1.setTitle("Lección 1");
        lesson1.setOrderIndex(1);

        Lesson lesson2 = new Lesson();
        lesson2.setTitle("Lección 2");
        lesson2.setOrderIndex(2);

        List<Lesson> lessons = Arrays.asList(lesson1, lesson2);

        // Paso 2: Mockear el comportamiento de los repos
        when(courseRepo.findById(courseId)).thenReturn(Optional.of(course));
        when(lessonRepo.findByCourseIdOrderByOrderIndexAsc(courseId)).thenReturn(lessons);

        // Paso 3: Llamar al servicio
        List<Lesson> result = lessonService.getLessonsByCourse(courseId)
                .collect(Collectors.toList());

        // Paso 4: Verificar que devuelve las lecciones ordenadas
        assertThat(result).hasSize(2);
        assertThat(result.get(0).getTitle()).isEqualTo("Lección 1");
        assertThat(result.get(0).getOrderIndex()).isEqualTo(1);
        assertThat(result.get(1).getTitle()).isEqualTo("Lección 2");
        assertThat(result.get(1).getOrderIndex()).isEqualTo(2);
    }

    /**
     * Prueba el método getLessonsByCourse() cuando el curso no existe.
     * Verifica que lanza IllegalArgumentException.
     */
    @Test
    public void testGetLessonsByCourseNotFound() {
        // Paso 1: Crear ID de curso mock
        UUID courseId = UUID.randomUUID();

        // Paso 2: Mockear que el curso no existe
        when(courseRepo.findById(courseId)).thenReturn(Optional.empty());

        // Paso 3: Llamar al servicio y verificar excepción
        assertThatThrownBy(() -> lessonService.getLessonsByCourse(courseId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Curso no encontrado");
    }
}