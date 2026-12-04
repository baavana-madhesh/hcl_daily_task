package com.jfs57.mentor_mentee.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "mentee")
public class Mentee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long menteeId;
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;
    @OneToMany(mappedBy = "mentee")
    private List<Session> sessions = new ArrayList<>();
    @OneToMany(mappedBy = "mentee")
    private List<LearningGoal> learningGoals = new ArrayList<>();
@OneToMany(mappedBy = "mentee")
private List<Enrollment> enrollments = new ArrayList<>();
    public Mentee() {

    }
}
