
package com.jfs57.mentor_mentee.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(
    name = "enrollment",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"mentee_id", "course_id"}
    )
)
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long enrollmentId;

    @ManyToOne
    @JoinColumn(name = "mentee_id", nullable = false)
    private Mentee mentee;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EnrollmentStatus status;

    @Column(nullable = false, updatable = false)
    private LocalDateTime enrolledAt;
@OneToMany(mappedBy = "enrollment")
private List<AssessmentAttempt> attempts = new ArrayList<>();
@OneToMany(mappedBy = "enrollment")
private List<Certificate> certificates = new ArrayList<>();
    public Enrollment() {
    }

    @PrePersist
    protected void onCreate() {
        enrolledAt = LocalDateTime.now();

        if (status == null) {
            status = EnrollmentStatus.ACTIVE;
        }
    }
}
