# SkillForge Relational Database ER Diagram

```mermaid
erDiagram
    USERS ||--o{ STUDENT_PROFILES : owns
    USERS ||--o{ INSTRUCTOR_PROFILES : owns
    USERS ||--o{ USER_ROLES : assigned
    ROLES ||--o{ USER_ROLES : defines
    QUESTION_CATEGORIES ||--o{ QUESTIONS : classifies
    EXAMINATIONS ||--o{ EXAM_SECTIONS : divides
    EXAMINATIONS ||--o{ EXAM_QUESTIONS : includes
    QUESTIONS ||--o{ EXAM_QUESTIONS : mapped
    USERS ||--o{ EXAM_ATTEMPTS : takes
    EXAMINATIONS ||--o{ EXAM_ATTEMPTS : tracks
    EXAM_ATTEMPTS ||--o{ STUDENT_ANSWERS : records
    EXAM_ATTEMPTS ||--|| EXAM_RESULTS : produces
    CODING_PROBLEMS ||--o{ TEST_CASES : defines
    CODING_PROBLEMS ||--o{ CODING_SUBMISSIONS : receives
    USERS ||--o{ CODING_SUBMISSIONS : submits
    USERS ||--o{ BOOKMARKS : saves
    USERS ||--o{ STUDY_NOTES : authors
    USERS ||--o{ REVISION_SCHEDULES : schedules
    USERS ||--o{ RESUMES : builds
    RESUMES ||--o{ RESUME_PROJECTS : showcases
    RESUMES ||--o{ CERTIFICATIONS : lists
    USERS ||--o{ LEADERBOARDS : ranks
    ACHIEVEMENTS ||--o{ USER_ACHIEVEMENTS : awards
    USERS ||--o{ USER_ACHIEVEMENTS : earns
    USERS ||--o{ NOTIFICATIONS : receives
```
