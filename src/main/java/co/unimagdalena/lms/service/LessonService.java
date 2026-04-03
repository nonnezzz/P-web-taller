package co.unimagdalena.lms.service;

import co.unimagdalena.lms.model.Lesson;
import co.unimagdalena.lms.repo.CourseRepo;
import co.unimagdalena.lms.repo.LessonRepo;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.stream.Stream;

/**
 * Servicio para gestionar las lecciones en el sistema LMS.
 * Maneja la lógica de negocio relacionada con las lecciones.
 */
@Service
public class LessonService {

    private final LessonRepo lessonRepo;
    private final CourseRepo courseRepo;

    public LessonService(LessonRepo lessonRepo, CourseRepo courseRepo) {
        this.lessonRepo = lessonRepo;
        this.courseRepo = courseRepo;
    }

    /**
     * Obtiene todas las lecciones de un curso específico, ordenadas por su posición (orderIndex).
     * Lógica: Las lecciones se devuelven en el orden correcto de aprendizaje.
     *
     * @param courseId El ID del curso.
     * @return Stream de lecciones ordenadas por orderIndex ascendente.
     * @throws IllegalArgumentException Si el curso no existe.
     */
    public Stream<Lesson> getLessonsByCourse(UUID courseId) {
        validateCourseExists(courseId);

        // Obtener las lecciones ordenadas por orderIndex y devolver un stream
        var lessons = lessonRepo.findByCourseIdOrderByOrderIndexAsc(courseId);
        Stream<Lesson> lessonStream = lessons.stream();

        return lessonStream;
    }

    private void validateCourseExists(UUID courseId) {
        courseRepo.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Curso no encontrado"));
    }
}