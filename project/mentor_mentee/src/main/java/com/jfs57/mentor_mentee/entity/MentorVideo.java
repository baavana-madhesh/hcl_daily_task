
package com.jfs57.mentor_mentee.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "mentor_video")
public class MentorVideo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long videoId;

    @ManyToOne
    @JoinColumn(name = "mentor_id", nullable = false)
    private Mentor mentor;

    @ManyToOne
    @JoinColumn(name = "skill_id")
    private Skill skill;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 1000)
    private String videoUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VideoType videoType;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public MentorVideo() {
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
