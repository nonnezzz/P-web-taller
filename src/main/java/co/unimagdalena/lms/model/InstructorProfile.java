package co.unimagdalena.lms.model;

import jakarta.persistence.*;
import java.util.UUID;

/**
 * Entidad que representa el perfil detallado de un instructor.
 * Tiene una relación uno a uno con la entidad Instructor.
 */
@Entity
@Table(name = "instructor_profile")
public class InstructorProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    private String phone;

    /**
     * Biografía del instructor (almacenada como TEXT en la base de datos).
     */
    @Column(columnDefinition = "TEXT")
    private String bio;

    /**
     * Instructor asociado a este perfil (relación uno a uno).
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "instructor_id", referencedColumnName = "id")
    private Instructor instructor;

    public InstructorProfile() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }
}