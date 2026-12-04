
package com.jfs57.mentor_mentee.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "certificate")
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long certificateId;

    @ManyToOne
    @JoinColumn(name = "enrollment_id", nullable = false)
    private Enrollment enrollment;

    @Column(nullable = false, unique = true)
    private String certificateCode;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CertificateType certificateType;

    @Column(nullable = false)
    private String title;

    @Column(length = 1000)
    private String certificateUrl;

    @Column(nullable = false, updatable = false)
    private LocalDateTime issuedAt;

    public Certificate() {
    }

    @PrePersist
    protected void onCreate() {
        issuedAt = LocalDateTime.now();
    }
}
