package com.jfs57.mentor_mentee.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity 
@Table(name="learning_goal") 
public class LearningGoal {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long goalId;
    @ManyToOne 
    @JoinColumn(name="mentee_id",nullable=false)
    private Mentee mentee;
    @Column(nullable=false)
    private String title;
    @Column(nullable=false,length=500)
    private String description;
    @Column (nullable=false)
    private LocalDate targetDate;
    @Min (value=0,message="Progress must be between 0 and 100")
    @Max (value=100,message="Progress must be between 0 and 100")
    @Column(nullable=false)
    private Integer progress;
    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private GoalStatus status;
    
@Column(nullable = false, updatable = false)
@OneToMany (mappedBy = "learningGoal")
    private List<ActionItem> actionItems = new ArrayList<>();
private LocalDateTime createdAt;
@PrePersist
protected void onCreate() {
    LocalDateTime now = LocalDateTime.now();
    createdAt = now;
    
}public LearningGoal() {
    }
}
