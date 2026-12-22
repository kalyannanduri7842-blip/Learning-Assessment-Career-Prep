-- SkillForge Normalized MySQL 8 Schema (30 Relational Tables)

CREATE TABLE roles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(40) NOT NULL UNIQUE,
    description VARCHAR(255)
);

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(120) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    email_verified BOOLEAN NOT NULL DEFAULT TRUE,
    reset_token VARCHAR(100),
    reset_token_expiry DATETIME NULL,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    INDEX idx_sf_users_email (email)
);

CREATE TABLE user_roles (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (role_id) REFERENCES roles(id)
);

CREATE TABLE student_profiles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    college_name VARCHAR(180) NOT NULL,
    degree VARCHAR(80),
    graduation_year INT,
    target_role VARCHAR(100),
    daily_streak INT NOT NULL DEFAULT 0,
    total_points INT NOT NULL DEFAULT 0,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE instructor_profiles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    specialization VARCHAR(150) NOT NULL,
    years_experience INT,
    bio VARCHAR(400),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE question_categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(40) NOT NULL UNIQUE,
    name VARCHAR(120) NOT NULL,
    domain_type VARCHAR(40) NOT NULL
);

CREATE TABLE questions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    category_id BIGINT NOT NULL,
    prompt VARCHAR(800) NOT NULL,
    option_a VARCHAR(300) NOT NULL,
    option_b VARCHAR(300) NOT NULL,
    option_c VARCHAR(300) NOT NULL,
    option_d VARCHAR(300) NOT NULL,
    correct_option VARCHAR(5) NOT NULL,
    explanation VARCHAR(600),
    difficulty VARCHAR(20) NOT NULL,
    created_by VARCHAR(150),
    FOREIGN KEY (category_id) REFERENCES question_categories(id)
);

CREATE TABLE examinations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    exam_code VARCHAR(40) NOT NULL UNIQUE,
    title VARCHAR(180) NOT NULL,
    category_id BIGINT NOT NULL,
    duration_minutes INT NOT NULL,
    marks_per_question DECIMAL(6,2) NOT NULL,
    negative_mark_per_wrong DECIMAL(6,2) NOT NULL DEFAULT 0.00,
    randomize_questions BOOLEAN NOT NULL DEFAULT TRUE,
    published BOOLEAN NOT NULL DEFAULT TRUE,
    created_by VARCHAR(150),
    created_at DATETIME NOT NULL,
    FOREIGN KEY (category_id) REFERENCES question_categories(id)
);

CREATE TABLE exam_sections (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    examination_id BIGINT NOT NULL,
    title VARCHAR(120) NOT NULL,
    section_order INT NOT NULL,
    FOREIGN KEY (examination_id) REFERENCES examinations(id)
);

CREATE TABLE exam_questions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    examination_id BIGINT NOT NULL,
    question_id BIGINT NOT NULL,
    section_id BIGINT NULL,
    FOREIGN KEY (examination_id) REFERENCES examinations(id),
    FOREIGN KEY (question_id) REFERENCES questions(id)
);

CREATE TABLE exam_attempts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    examination_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    started_at DATETIME NOT NULL,
    expires_at DATETIME NOT NULL,
    submitted_at DATETIME NULL,
    status VARCHAR(30) NOT NULL,
    FOREIGN KEY (examination_id) REFERENCES examinations(id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE student_answers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    attempt_id BIGINT NOT NULL,
    question_id BIGINT NOT NULL,
    selected_option VARCHAR(5),
    marked_for_review BOOLEAN NOT NULL DEFAULT FALSE,
    FOREIGN KEY (attempt_id) REFERENCES exam_attempts(id),
    FOREIGN KEY (question_id) REFERENCES questions(id)
);

CREATE TABLE exam_results (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    attempt_id BIGINT NOT NULL UNIQUE,
    total_questions INT NOT NULL,
    correct_count INT NOT NULL,
    wrong_count INT NOT NULL,
    score DECIMAL(8,2) NOT NULL,
    max_score DECIMAL(8,2) NOT NULL,
    accuracy_percent DECIMAL(5,2) NOT NULL,
    evaluated_at DATETIME NOT NULL,
    FOREIGN KEY (attempt_id) REFERENCES exam_attempts(id)
);

CREATE TABLE coding_problems (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    problem_code VARCHAR(40) NOT NULL UNIQUE,
    title VARCHAR(180) NOT NULL,
    language VARCHAR(30) NOT NULL,
    difficulty VARCHAR(20) NOT NULL,
    topic VARCHAR(80) NOT NULL,
    description VARCHAR(1200) NOT NULL,
    sample_input VARCHAR(400),
    sample_output VARCHAR(400),
    starter_code VARCHAR(1000)
);

CREATE TABLE test_cases (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    coding_problem_id BIGINT NOT NULL,
    input_data VARCHAR(400) NOT NULL,
    expected_output VARCHAR(400) NOT NULL,
    is_sample BOOLEAN NOT NULL DEFAULT FALSE,
    FOREIGN KEY (coding_problem_id) REFERENCES coding_problems(id)
);

CREATE TABLE coding_submissions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    coding_problem_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    language VARCHAR(30) NOT NULL,
    source_code VARCHAR(4000) NOT NULL,
    verdict VARCHAR(40) NOT NULL,
    passed_cases INT NOT NULL,
    total_cases INT NOT NULL,
    execution_ms BIGINT NOT NULL,
    submitted_at DATETIME NOT NULL,
    FOREIGN KEY (coding_problem_id) REFERENCES coding_problems(id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE interview_questions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    topic VARCHAR(100) NOT NULL,
    difficulty VARCHAR(20) NOT NULL,
    question VARCHAR(600) NOT NULL,
    model_answer VARCHAR(1500) NOT NULL
);

CREATE TABLE bookmarks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    target_type VARCHAR(40) NOT NULL,
    target_id BIGINT NOT NULL,
    created_at DATETIME NOT NULL,
    UNIQUE KEY uk_bm_user_target (user_id, target_type, target_id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE study_notes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    interview_question_id BIGINT NULL,
    title VARCHAR(180) NOT NULL,
    content VARCHAR(1500) NOT NULL,
    updated_at DATETIME NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE learning_progress (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    topic VARCHAR(100) NOT NULL,
    completed_items INT NOT NULL DEFAULT 0,
    total_items INT NOT NULL DEFAULT 10,
    minutes_spent INT NOT NULL DEFAULT 0,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE revision_schedules (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    interview_question_id BIGINT NOT NULL,
    next_review_date DATE NOT NULL,
    interval_days INT NOT NULL DEFAULT 3,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (interview_question_id) REFERENCES interview_questions(id)
);

CREATE TABLE resumes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    template_name VARCHAR(40) NOT NULL,
    headline VARCHAR(200),
    summary VARCHAR(1000),
    skills_csv VARCHAR(600),
    education_summary VARCHAR(500),
    achievements_summary VARCHAR(600),
    updated_at DATETIME NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE resume_projects (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    resume_id BIGINT NOT NULL,
    title VARCHAR(180) NOT NULL,
    tech_stack VARCHAR(200),
    description VARCHAR(600),
    FOREIGN KEY (resume_id) REFERENCES resumes(id)
);

CREATE TABLE certifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    resume_id BIGINT NOT NULL,
    title VARCHAR(180) NOT NULL,
    issuer VARCHAR(150) NOT NULL,
    issue_date DATE,
    FOREIGN KEY (resume_id) REFERENCES resumes(id)
);

CREATE TABLE leaderboards (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    college_name VARCHAR(180) NOT NULL,
    total_points INT NOT NULL DEFAULT 0,
    weekly_points INT NOT NULL DEFAULT 0,
    monthly_points INT NOT NULL DEFAULT 0,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE point_ledger (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    source_type VARCHAR(40) NOT NULL,
    source_entity_id BIGINT NOT NULL,
    points_awarded INT NOT NULL,
    awarded_at DATETIME NOT NULL,
    UNIQUE KEY uk_pts_dedup (user_id, source_type, source_entity_id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE achievements (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(40) NOT NULL UNIQUE,
    name VARCHAR(120) NOT NULL,
    description VARCHAR(300) NOT NULL,
    badge_icon VARCHAR(40) NOT NULL
);

CREATE TABLE user_achievements (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    achievement_id BIGINT NOT NULL,
    earned_at DATETIME NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (achievement_id) REFERENCES achievements(id)
);

CREATE TABLE notifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    title VARCHAR(180) NOT NULL,
    message VARCHAR(400) NOT NULL,
    category VARCHAR(40) NOT NULL,
    is_read BOOLEAN NOT NULL DEFAULT FALSE,
    created_at DATETIME NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE announcements (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(180) NOT NULL,
    content VARCHAR(600) NOT NULL,
    created_by VARCHAR(150) NOT NULL,
    created_at DATETIME NOT NULL
);

CREATE TABLE audit_logs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    actor_username VARCHAR(150) NOT NULL,
    action VARCHAR(80) NOT NULL,
    entity_type VARCHAR(80) NOT NULL,
    entity_id VARCHAR(80),
    details VARCHAR(400),
    ip_address VARCHAR(64),
    created_at DATETIME NOT NULL
);
