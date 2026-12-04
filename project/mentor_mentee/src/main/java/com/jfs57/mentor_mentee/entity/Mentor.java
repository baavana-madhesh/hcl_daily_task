
package com.jfs57.mentor_mentee.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "mentor")
public class Mentor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mentorId;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(nullable = false)
    private Integer experience;

    @ManyToMany
    @JoinTable(
        name = "mentor_skill",
        joinColumns = @JoinColumn(name = "mentor_id"),
        inverseJoinColumns = @JoinColumn(name = "skill_id"),
        uniqueConstraints = @UniqueConstraint(
            columnNames = {"mentor_id", "skill_id"}
        )
    )
    private List<Skill> skills = new ArrayList<>();

    @Column(nullable = false, length = 500)
    private String bio;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal sessionFee;

    // Mentor's time zone, e.g. Asia/Kolkata
    @Column(nullable = false, length = 64)
    private String timeZone = "Asia/Kolkata";

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VerificationStatus verificationStatus;

    @OneToMany(mappedBy = "mentor")
    private List<MentorAvailability> availabilities = new ArrayList<>();

    @OneToMany(mappedBy = "mentor")
    private List<Session> sessions = new ArrayList<>();

    @OneToMany(mappedBy = "mentor")
    private List<MentorVideo> videos = new ArrayList<>();

    public Mentor() {
    }

    public Long getMentorId() {
        return mentorId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Integer getExperience() {
        return experience;
    }

    public void setExperience(Integer experience) {
        this.experience = experience;
    }

    public List<Skill> getSkills() {
        return skills;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public BigDecimal getSessionFee() {
        return sessionFee;
    }

    public void setSessionFee(BigDecimal sessionFee) {
        this.sessionFee = sessionFee;
    }

    public String getTimeZone() {
        return timeZone;
    }

    public void setTimeZone(String timeZone) {
        this.timeZone = timeZone;
    }

    public VerificationStatus getVerificationStatus() {
        return verificationStatus;
    }

    public void setVerificationStatus(VerificationStatus verificationStatus) {
        this.verificationStatus = verificationStatus;
    }
}
