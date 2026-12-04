# Day 18 – Task 2: JFS-57 Mentor–Mentee Platform ER Diagram

## 1. Project Overview

The Mentor–Mentee Session Booking Platform helps mentees find mentors, book sessions, track learning goals, and receive feedback.

Mentors can manage their profiles, expertise, availability, and session activities. Admins can monitor the platform through an analytics dashboard.

## 2. Core Database Entities

| Entity | Purpose |
|---|---|
| User | Stores registration, login and role information |
| Mentor | Stores mentor profile details |
| Mentee | Stores mentee profile details |
| Skill | Stores available skills and expertise |
| MentorSkill | Maps mentors to their skills |
| Availability | Stores weekly mentor availability |
| Session | Stores session booking details |
| LearningGoal | Stores mentee learning goals |
| GoalProgress | Tracks learning goal progress |
| SessionNote | Stores mentor session notes |
| ActionItem | Stores tasks assigned to mentees |
| Feedback | Stores mentee feedback |
| MentorMatch | Stores intelligent mentor matching suggestions |

## 3. Project Modules

1. Authentication and role-based access
2. Mentor profile and expertise management
3. Weekly availability management
4. Mentor search and matching
5. Session booking and cancellation
6. Learning goals and progress tracking
7. Session notes and action items
8. Mentee feedback
9. Admin analytics dashboard

## 4. Entity Attributes and Keys

### 1. User

| Column | Data Type | Key |
|---|---|---|
| user_id | BIGINT | PK |
| name | VARCHAR(100) | |
| email | VARCHAR(150) | UNIQUE |
| password | VARCHAR(255) | |
| role | VARCHAR(20) | |
| created_at | DATETIME | |

Purpose: Stores login credentials and role information for Admin, Mentor and Mentee.

### 2. Mentor

| Column | Data Type | Key |
|---|---|---|
| mentor_id | BIGINT | PK |
| user_id | BIGINT | FK |
| qualification | VARCHAR(150) | |
| experience_years | INT | |
| bio | TEXT | |

### 3. Mentee

| Column | Data Type | Key |
|---|---|---|
| mentee_id | BIGINT | PK |
| user_id | BIGINT | FK |
| education | VARCHAR(100) | |
| interests | TEXT | |

### 4. Skill

| Column | Data Type | Key |
|---|---|---|
| skill_id | BIGINT | PK |
| skill_name | VARCHAR(100) | UNIQUE |

### 5. MentorSkill

| Column | Data Type | Key |
|---|---|---|
| mentor_id | BIGINT | PK, FK |
| skill_id | BIGINT | PK, FK |

### 6. Availability

| Column | Data Type | Key |
|---|---|---|
| availability_id | BIGINT | PK |
| mentor_id | BIGINT | FK |
| day_of_week | VARCHAR(15) | |
| start_time | TIME | |
| end_time | TIME | |

### 7. Session

| Column | Data Type | Key |
|---|---|---|
| session_id | BIGINT | PK |
| mentor_id | BIGINT | FK |
| mentee_id | BIGINT | FK |
| session_date | DATE | |
| start_time | TIME | |
| end_time | TIME | |
| status | VARCHAR(20) | |

### 8. LearningGoal

| Column | Data Type | Key |
|---|---|---|
| goal_id | BIGINT | PK |
| mentee_id | BIGINT | FK |
| goal_title | VARCHAR(150) | |
| description | TEXT | |
| target_date | DATE | |

### 9. GoalProgress

| Column | Data Type | Key |
|---|---|---|
| progress_id | BIGINT | PK |
| goal_id | BIGINT | FK |
| progress_description | TEXT | |
| progress_percentage | DECIMAL(5,2) | |
| updated_at | DATETIME | |

### 10. SessionNote

| Column | Data Type | Key |
|---|---|---|
| note_id | BIGINT | PK |
| session_id | BIGINT | FK |
| mentor_id | BIGINT | FK |
| note_content | TEXT | |

### 11. ActionItem

| Column | Data Type | Key |
|---|---|---|
| action_item_id | BIGINT | PK |
| session_id | BIGINT | FK |
| mentee_id | BIGINT | FK |
| description | TEXT | |
| status | VARCHAR(20) | |
| due_date | DATE | |

### 12. Feedback

| Column | Data Type | Key |
|---|---|---|
| feedback_id | BIGINT | PK |
| session_id | BIGINT | FK |
| mentee_id | BIGINT | FK |
| rating | INT | |
| comments | TEXT | |

### 13. MentorMatch

| Column | Data Type | Key |
|---|---|---|
| match_id | BIGINT | PK |
| mentee_id | BIGINT | FK |
| mentor_id | BIGINT | FK |
| match_score | DECIMAL(5,2) | |
| suggested_at | DATETIME | |

## 5. Entity Relationships and Cardinalities

| Parent Entity | Child Entity | Relationship | Explanation |
|---|---|---|---|
| User | Mentor | 1:0..1 | A user may have one mentor profile |
| User | Mentee | 1:0..1 | A user may have one mentee profile |
| Mentor | Availability | 1:N | A mentor can define multiple availability slots |
| Mentor | Session | 1:N | A mentor can conduct multiple sessions |
| Mentee | Session | 1:N | A mentee can book multiple sessions |
| Mentor | MentorSkill | 1:N | A mentor can have multiple skill mappings |
| Skill | MentorSkill | 1:N | A skill can belong to multiple mentors |
| Mentee | LearningGoal | 1:N | A mentee can define multiple goals |
| LearningGoal | GoalProgress | 1:N | A goal can have multiple progress updates |
| Session | SessionNote | 1:N | A session can have multiple notes |
| Session | ActionItem | 1:N | A session can generate multiple action items |
| Session | Feedback | 1:0..1 | A session can receive at most one feedback record |
| Mentee | Feedback | 1:N | A mentee can submit multiple feedback records |
| Mentee | MentorMatch | 1:N | A mentee can receive multiple mentor suggestions |
| Mentor | MentorMatch | 1:N | A mentor can appear in multiple matching suggestions |

### Important Relationship Notes

1. Mentor and Skill have a many-to-many relationship implemented through MentorSkill.
2. User is separated from Mentor and Mentee to support role-based authentication.
3. Each session is associated with one mentor and one mentee.
4. Feedback is optional and limited to one record per session in this design.
5. MentorMatch stores suggested mentor matches and their matching scores.

## 6. Complete Entity Relationship Diagram

```mermaid
erDiagram
    USER ||--o| MENTOR : has_profile
    USER ||--o| MENTEE : has_profile

    MENTOR ||--o{ MENTOR_SKILL : has
    SKILL ||--o{ MENTOR_SKILL : assigned_to

    MENTOR ||--o{ AVAILABILITY : defines
    MENTOR ||--o{ SESSION : conducts
    MENTEE ||--o{ SESSION : books

    MENTEE ||--o{ LEARNING_GOAL : creates
    LEARNING_GOAL ||--o{ GOAL_PROGRESS : tracks

    SESSION ||--o{ SESSION_NOTE : contains
    SESSION ||--o{ ACTION_ITEM : generates
    MENTEE ||--o{ ACTION_ITEM : receives

    SESSION ||--o| FEEDBACK : receives
    MENTEE ||--o{ FEEDBACK : submits

    MENTEE ||--o{ MENTOR_MATCH : receives
    MENTOR ||--o{ MENTOR_MATCH : suggested

    USER {
        BIGINT user_id PK
        VARCHAR name
        VARCHAR email UK
        VARCHAR password
        VARCHAR role
        DATETIME created_at
    }

    MENTOR {
        BIGINT mentor_id PK
        BIGINT user_id FK
        VARCHAR qualification
        INT experience_years
        TEXT bio
    }

    MENTEE {
        BIGINT mentee_id PK
        BIGINT user_id FK
        VARCHAR education
        TEXT interests
    }

    SKILL {
        BIGINT skill_id PK
        VARCHAR skill_name UK
    }

    MENTOR_SKILL {
        BIGINT mentor_id PK, FK
        BIGINT skill_id PK, FK
    }

    AVAILABILITY {
        BIGINT availability_id PK
        BIGINT mentor_id FK
        VARCHAR day_of_week
        TIME start_time
        TIME end_time
    }

    SESSION {
        BIGINT session_id PK
        BIGINT mentor_id FK
        BIGINT mentee_id FK
        DATE session_date
        TIME start_time
        TIME end_time
        VARCHAR status
    }

    LEARNING_GOAL {
        BIGINT goal_id PK
        BIGINT mentee_id FK
        VARCHAR goal_title
        TEXT description
        DATE target_date
    }

    GOAL_PROGRESS {
        BIGINT progress_id PK
        BIGINT goal_id FK
        TEXT progress_description
        DECIMAL progress_percentage
        DATETIME updated_at
    }

    SESSION_NOTE {
        BIGINT note_id PK
        BIGINT session_id FK
        BIGINT mentor_id FK
        TEXT note_content
    }

    ACTION_ITEM {
        BIGINT action_item_id PK
        BIGINT session_id FK
        BIGINT mentee_id FK
        TEXT description
        VARCHAR status
        DATE due_date
    }

    FEEDBACK {
        BIGINT feedback_id PK
        BIGINT session_id FK
        BIGINT mentee_id FK
        INT rating
        TEXT comments
    }

    MENTOR_MATCH {
        BIGINT match_id PK
        BIGINT mentee_id FK
        BIGINT mentor_id FK
        DECIMAL match_score
        DATETIME suggested_at
    }
```

### Explanation

- USER stores login credentials and user roles.
- MENTOR and MENTEE store their respective profile details.
- MENTOR_SKILL connects mentors with their skills.
- AVAILABILITY stores weekly mentor availability.
- SESSION stores mentor-mentee bookings.
- LEARNING_GOAL and GOAL_PROGRESS track mentee development.
- SESSION_NOTE and ACTION_ITEM store session notes and assigned tasks.
- FEEDBACK stores mentee reviews.
- MENTOR_MATCH stores suggested mentor matches and matching scores.

**Double-booking prevention:** The application must validate overlapping session times before confirming a booking. This is a business rule that needs additional validation and transaction handling; the ER relationship alone does not prevent double-booking.

## 7. Normalization and 3NF Justification

The Mentor-Mentee Session Booking Platform database is designed to follow Third Normal Form (3NF).

### First Normal Form (1NF)
- Each table contains a primary key.
- Every column stores atomic values.
- Multiple mentor skills are stored separately using the MentorSkill junction table.

### Second Normal Form (2NF)
- Every non-key attribute depends on the complete primary key.
- The MentorSkill table uses a composite primary key (mentor_id, skill_id).
- No partial dependencies are present in the junction table.

### Third Normal Form (3NF)
- Non-key attributes depend only on their table's primary key.
- User authentication details are separated from Mentor and Mentee profile details.
- Skill information is stored independently in the Skill table.
- MentorSkill connects mentors and skills without duplicating skill names.

### Benefits
1. Reduces duplicate data.
2. Prevents insertion, update and deletion anomalies.
3. Improves data consistency.
4. Maintains referential integrity using foreign keys.
5. Makes database maintenance easier.

**Conclusion:** The proposed database design follows 1NF, 2NF and 3NF principles and supports the core requirements of the Mentor-Mentee Session Booking Platform.