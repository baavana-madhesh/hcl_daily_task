package com.jfs57.mentor_mentee.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table (name="session_note")
public class SessionNote {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long noteId;
    @OneToOne
    @JoinColumn (name="session_id",nullable = false,unique = true)
    private Session session;
    @Column (nullable = false)
    private String notes;
    @Column (nullable = false,updatable = false)
    private LocalDateTime createdAt;
    @Column (nullable = false)
    private LocalDateTime updatedAt;
    public SessionNote() {
    }
    @PrePersist
protected void onCreate() {
    LocalDateTime now = LocalDateTime.now();
    createdAt = now;
    updatedAt = now;
}

@PreUpdate
protected void onUpdate() {
    updatedAt = LocalDateTime.now();
}
}
