package co.unimagdalena.lms.model;

import jakarta.persistence.*;
import java.util.UUID;

/**
 * Entidad que representa una lección dentro de un curso en el LMS.
 * Las lecciones están ordenadas por un índice para mantener la secuencia de aprendizaje.
 */
@Entity
@Table(name = "lesson")
public class Lesson {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private String title;

    /**
     * Índice que define el orden de la lección dentro del curso.
     * Valores más bajos aparecen primero en la secuencia de aprendizaje.
     */
    @Column(name = "order_index")
    private int orderIndex;

    /**
     * Curso al que pertenece esta lección.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    public Lesson() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getOrderIndex() {
        return orderIndex;
    }

    public void setOrderIndex(int orderIndex) {
        this.orderIndex = orderIndex;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
}