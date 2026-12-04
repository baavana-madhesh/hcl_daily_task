
package com.jfs57.mentor_mentee.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "assessment_attempt")
public class AssessmentAttempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long attemptId;

    @ManyToOne
    @JoinColumn(name = "assessment_id", nullable = false)
    private Assessment assessment;

    @ManyToOne
    @JoinColumn(name = "enrollment_id", nullable = false)
    private Enrollment enrollment;

    @Column(nullable = false)
    private Integer score;

    @Column(nullable = false)
    private Boolean passed;

    @Column(nullable = false, updatable = false)
    private LocalDateTime attemptedAt;

    public AssessmentAttempt() {
    }

    @PrePersist
    protected void onCreate() {
        attemptedAt = LocalDateTime.now();
    }
}
