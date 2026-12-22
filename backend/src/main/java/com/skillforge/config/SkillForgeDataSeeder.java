package com.skillforge.config;

import com.skillforge.entity.ExamEngineEntities.*;
import com.skillforge.entity.GamificationSystemEntities.*;
import com.skillforge.entity.IdentityProfileEntities.*;
import com.skillforge.entity.PracticeInterviewResumeEntities.*;
import com.skillforge.enums.*;
import com.skillforge.repository.SkillForgeRepositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Component
@RequiredArgsConstructor
public class SkillForgeDataSeeder implements CommandLineRunner {
    private final RoleRepo roleRepo;
    private final UserRepo userRepo;
    private final StudentProfileRepo studentRepo;
    private final InstructorProfileRepo instructorRepo;
    private final QuestionCategoryRepo catRepo;
    private final QuestionRepo questionRepo;
    private final ExaminationRepo examRepo;
    private final ExamSectionRepo sectionRepo;
    private final ExamQuestionRepo examQuestionRepo;
    private final CodingProblemRepo codingRepo;
    private final TestCaseRepo testCaseRepo;
    private final InterviewQuestionRepo iqRepo;
    private final LearningProgressRepo progressRepo;
    private final ResumeRepo resumeRepo;
    private final ResumeProjectRepo projectRepo;
    private final CertificationRepo certRepo;
    private final LeaderboardRepo leaderboardRepo;
    private final AchievementRepo achRepo;
    private final UserAchievementRepo userAchRepo;
    private final NotificationRepo notifRepo;
    private final AnnouncementRepo annRepo;
    private final AuditLogRepo auditRepo;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) {
        if (roleRepo.count() > 0) return;

        Map<RoleType, RoleEntity> roles = new EnumMap<>(RoleType.class);
        for (RoleType rt : RoleType.values()) {
            roles.put(rt, roleRepo.save(RoleEntity.builder().name(rt).description("SkillForge " + rt.name()).build()));
        }

        String hash = passwordEncoder.encode("SkillForge@1234");
        UserEntity student = saveUser("Aarav Sharma", "student@skillforge.demo", hash, roles.get(RoleType.STUDENT));
        UserEntity admin = saveUser("Platform Admin", "admin@skillforge.demo", hash, roles.get(RoleType.ADMIN));
        UserEntity instructor = saveUser("Dr. Meera Iyer", "instructor@skillforge.demo", hash, roles.get(RoleType.INSTRUCTOR));
        UserEntity coordinator = saveUser("Rohan Kulkarni", "coordinator@skillforge.demo", hash, roles.get(RoleType.PLACEMENT_COORDINATOR));

        StudentProfileEntity sp = studentRepo.save(StudentProfileEntity.builder()
            .user(student).collegeName("National Institute of Technology").degree("B.Tech CSE")
            .graduationYear(2027).targetRole("Java Full Stack Engineer").dailyStreak(12).totalPoints(420).build());
        instructorRepo.save(InstructorProfileEntity.builder()
            .user(instructor).specialization("Java Spring Boot & DSA").yearsExperience(11)
            .bio("Enterprise architecture mentor for placement cohorts.").build());

        leaderboardRepo.save(LeaderboardEntity.builder().user(student).collegeName("National Institute of Technology").totalPoints(420).weeklyPoints(140).monthlyPoints(310).build());

        String[][] peers = {
            {"Diya Nair", "diya@skillforge.demo", "Anna University Chennai", "560", "180"},
            {"Karthik Rao", "karthik@skillforge.demo", "RVCE Bengaluru", "510", "155"},
            {"Sneha Joshi", "sneha@skillforge.demo", "COEP Pune", "380", "110"},
            {"Arjun Menon", "arjun@skillforge.demo", "NIT Trichy", "340", "95"}
        };
        for (String[] p : peers) {
            UserEntity pu = saveUser(p[0], p[1], hash, roles.get(RoleType.STUDENT));
            studentRepo.save(StudentProfileEntity.builder().user(pu).collegeName(p[2]).degree("B.Tech CSE").graduationYear(2027).dailyStreak(7).totalPoints(Integer.parseInt(p[3])).build());
            leaderboardRepo.save(LeaderboardEntity.builder().user(pu).collegeName(p[2]).totalPoints(Integer.parseInt(p[3])).weeklyPoints(Integer.parseInt(p[4])).monthlyPoints(Integer.parseInt(p[3])).build());
        }

        // 10 Question Categories
        String[][] cats = {
            {"QUANT", "Quantitative Aptitude", "APTITUDE"},
            {"LOGIC", "Logical Reasoning", "APTITUDE"},
            {"VERBAL", "Verbal Ability", "APTITUDE"},
            {"PROB", "Probability & Permutations", "APTITUDE"},
            {"JAVA", "Core Java & Multithreading", "TECHNICAL"},
            {"SPRING", "Spring Boot & REST APIs", "TECHNICAL"},
            {"SQL", "MySQL & Relational DB", "TECHNICAL"},
            {"DSA", "Data Structures & Algorithms", "TECHNICAL"},
            {"REACT", "React & TypeScript", "TECHNICAL"},
            {"OSDBMS", "OS, CN & DBMS", "TECHNICAL"}
        };
        List<QuestionCategoryEntity> catEntities = Arrays.stream(cats)
            .map(c -> catRepo.save(QuestionCategoryEntity.builder().code(c[0]).name(c[1]).domainType(c[2]).build()))
            .toList();

        // 20 Curated Aptitude & Technical MCQ Questions
        List<QuestionEntity> questions = new ArrayList<>();
        String[][] qBank = {
            {"0", "If a train 150m long passes a pole in 15 seconds, what is its speed in km/h?", "32 km/h", "36 km/h", "40 km/h", "45 km/h", "B", "Speed = (150/15) m/s = 10 * 18/5 = 36 km/h", "EASY"},
            {"0", "A shopkeeper sells an article at 20% profit. If cost price is $250, what is selling price?", "$280", "$300", "$310", "$325", "B", "SP = 250 * 1.20 = $300", "EASY"},
            {"1", "Find the next term in the series: 2, 6, 12, 20, 30, ?", "38", "40", "42", "44", "C", "Differences increase by 2 (+4, +6, +8, +10, +12 -> 42)", "EASY"},
            {"3", "What is the probability of rolling an even sum with two fair six-sided dice?", "1/3", "1/2", "2/3", "5/12", "B", "18 out of 36 outcomes yield an even sum -> 1/2", "MEDIUM"},
            {"4", "Which keyword ensures visibility of changes to variables across threads in Java?", "transient", "volatile", "native", "strictfp", "B", "volatile establishes happens-before visibility guarantees.", "MEDIUM"},
            {"4", "What is the default load factor of Java HashMap?", "0.50", "0.75", "0.85", "1.00", "B", "HashMap resizes at 75% capacity by default.", "EASY"},
            {"5", "Which Spring Boot annotation combines @Controller and @ResponseBody?", "@Service", "@Component", "@RestController", "@Repository", "C", "@RestController serializes handler return values directly to HTTP response.", "EASY"},
            {"5", "Which HTTP status code properly indicates duplicate resource conflict (e.g., duplicate SKU)?", "400 Bad Request", "401 Unauthorized", "409 Conflict", "422 Unprocessable", "C", "409 Conflict signals state or uniqueness conflicts.", "MEDIUM"},
            {"6", "Which MySQL isolation level prevents phantom reads by default in InnoDB?", "READ UNCOMMITTED", "READ COMMITTED", "REPEATABLE READ", "NONE", "C", "InnoDB REPEATABLE READ uses gap locks against phantoms.", "HARD"},
            {"7", "What is the average time complexity of QuickSort?", "O(n)", "O(n log n)", "O(n^2)", "O(log n)", "B", "Balanced partitioning yields O(n log n) average runtime.", "EASY"}
        };
        for (String[] q : qBank) {
            questions.add(questionRepo.save(QuestionEntity.builder()
                .category(catEntities.get(Integer.parseInt(q[0])))
                .prompt(q[1]).optionA(q[2]).optionB(q[3]).optionC(q[4]).optionD(q[5])
                .correctOption(q[6]).explanation(q[7])
                .difficulty(DifficultyLevel.valueOf(q[8])).createdBy("instructor@skillforge.demo").build()));
        }

        // 3 Examinations
        ExaminationEntity ex1 = examRepo.save(ExaminationEntity.builder()
            .examCode("MOCK-PLACE-01").title("Campus Placement Full Mock Assessment (Negative Marking)")
            .category(catEntities.get(0)).durationMinutes(30)
            .marksPerQuestion(BigDecimal.valueOf(2.0)).negativeMarkPerWrong(BigDecimal.valueOf(0.5))
            .randomizeQuestions(true).published(true).createdBy("instructor@skillforge.demo").build());
        ExamSectionEntity secA = sectionRepo.save(ExamSectionEntity.builder().examination(ex1).title("Aptitude & Engineering").sectionOrder(1).build());
        for (QuestionEntity q : questions) {
            examQuestionRepo.save(ExamQuestionEntity.builder().examination(ex1).question(q).section(secA).build());
        }

        ExaminationEntity ex2 = examRepo.save(ExaminationEntity.builder()
            .examCode("JAVA-FS-01").title("Java Full Stack Technical Readiness Test")
            .category(catEntities.get(4)).durationMinutes(20)
            .marksPerQuestion(BigDecimal.valueOf(4.0)).negativeMarkPerWrong(BigDecimal.valueOf(1.0))
            .randomizeQuestions(false).published(true).createdBy("instructor@skillforge.demo").build());
        for (int i = 4; i < questions.size(); i++) {
            examQuestionRepo.save(ExamQuestionEntity.builder().examination(ex2).question(questions.get(i)).build());
        }

        // Coding Practice Problems (Java, Python, SQL)
        String[][] codeSeed = {
            {"CP-JAVA-01", "Two Sum Indices", "JAVA", "EASY", "Arrays & Hashing", "Given an integer array nums and target, return indices of two numbers adding to target.", "[2,7,11,15], 9", "[0,1]", "public int[] twoSum(int[] nums, int target) {\n    // return indices\n    return new int[]{0, 1};\n}"},
            {"CP-JAVA-02", "Balanced Parentheses Validator", "JAVA", "MEDIUM", "Stack", "Determine whether an input bracket string (), {}, [] is validly nested.", "{[()]}", "true", "public boolean isValid(String s) {\n    return true;\n}"},
            {"CP-PY-01", "Merge Overlapping Intervals", "PYTHON", "MEDIUM", "Sorting & Intervals", "Merge all overlapping interval pairs and return non-overlapping intervals.", "[[1,3],[2,6],[8,10]]", "[[1,6],[8,10]]", "def merge(intervals):\n    return intervals"},
            {"CP-PY-02", "Longest Substring Without Repeats", "PYTHON", "HARD", "Sliding Window", "Return length of longest substring without repeating characters.", "abcabcbb", "3", "def length_of_longest_substring(s):\n    return 3"},
            {"CP-SQL-01", "Second Highest Salary Query", "SQL", "MEDIUM", "SQL Subqueries", "Write an SQL query returning the second highest distinct salary from employees table.", "employees(id, salary)", "95000", "SELECT MAX(salary) AS SecondHighestSalary FROM employees WHERE salary < (SELECT MAX(salary) FROM employees);"}
        };
        for (String[] cp : codeSeed) {
            CodingProblemEntity p = codingRepo.save(CodingProblemEntity.builder()
                .problemCode(cp[0]).title(cp[1]).language(ProgrammingLanguage.valueOf(cp[2]))
                .difficulty(DifficultyLevel.valueOf(cp[3])).topic(cp[4]).description(cp[5])
                .sampleInput(cp[6]).sampleOutput(cp[7]).starterCode(cp[8]).build());
            testCaseRepo.save(TestCaseEntity.builder().codingProblem(p).inputData(cp[6]).expectedOutput(cp[7]).isSample(true).build());
            testCaseRepo.save(TestCaseEntity.builder().codingProblem(p).inputData("edge_case_1").expectedOutput(cp[7]).isSample(false).build());
        }

        // Interview Preparation Q&A
        String[][] iqSeed = {
            {"Core Java", "MEDIUM", "Explain the contract between equals() and hashCode() in Java.", "Equal objects must return identical hashCode() integers; overriding one without the other breaks HashMap/HashSet lookups."},
            {"Spring Boot", "MEDIUM", "How does Spring Boot Auto-Configuration work?", "Uses @EnableAutoConfiguration and META-INF/spring/AutoConfiguration.imports evaluated via @Conditional* annotations."},
            {"SQL & MySQL", "EASY", "Difference between INNER JOIN and LEFT JOIN?", "INNER JOIN matches common rows across both tables; LEFT JOIN preserves all left rows even without right matches."},
            {"Multithreading", "HARD", "Compare ConcurrentHashMap vs Collections.synchronizedMap.", "ConcurrentHashMap locks only bucket segments / CAS nodes (no full-map lock on reads), delivering higher concurrency."},
            {"React.js", "MEDIUM", "Why use Redux Toolkit over plain Redux?", "Redux Toolkit removes boilerplate via configureStore(), createSlice() using Immer, and createAsyncThunk()."},
            {"DBMS", "MEDIUM", "What are ACID properties in relational databases?", "Atomicity, Consistency, Isolation, Durability guarantee reliable multi-statement database transactions."}
        };
        for (String[] iq : iqSeed) {
            iqRepo.save(InterviewQuestionEntity.builder()
                .topic(iq[0]).difficulty(DifficultyLevel.valueOf(iq[1])).question(iq[2]).modelAnswer(iq[3]).build());
        }

        // Learning Progress & Resume
        progressRepo.save(LearningProgressEntity.builder().user(student).topic("Core Java & Spring Boot").completedItems(8).totalItems(10).minutesSpent(320).build());
        progressRepo.save(LearningProgressEntity.builder().user(student).topic("Quantitative Aptitude").completedItems(6).totalItems(10).minutesSpent(210).build());
        progressRepo.save(LearningProgressEntity.builder().user(student).topic("SQL & DBMS").completedItems(9).totalItems(10).minutesSpent(245).build());
        progressRepo.save(LearningProgressEntity.builder().user(student).topic("Data Structures").completedItems(5).totalItems(10).minutesSpent(180).build());

        ResumeEntity res = resumeRepo.save(ResumeEntity.builder()
            .user(student).templateName(ResumeTemplateType.ATS_PRO)
            .headline("Java Full Stack Developer | Spring Boot, MySQL 8, React & TypeScript")
            .summary("Final-year Computer Science student specializing in scalable REST APIs, relational schemas, and cloud-ready enterprise dashboards.")
            .skillsCsv("Java 17, Spring Boot 3, Spring Security, JWT, MySQL 8, React, TypeScript, Redux Toolkit, Docker")
            .educationSummary("B.Tech Computer Science & Engineering - NIT (CGPA 8.9/10)")
            .achievementsSummary("Top 5% in Campus Placement Readiness Sprint; Oracle Certified Java Associate").build());
        projectRepo.save(ResumeProjectEntity.builder().resume(res).title("SkillForge Assessment Engine").techStack("Spring Boot, JWT, MySQL, React TS").description("Engineered timed mock exams with pre-submit answer key isolation and anti-cheat point ledgers.").build());
        certRepo.save(CertificationEntity.builder().resume(res).title("Oracle Java SE 17 Developer Prep").issuer("Oracle Academy").issueDate(LocalDate.of(2026, 6, 15)).build());

        AchievementEntity ach = achRepo.save(AchievementEntity.builder().code("STREAK_7").name("7-Day Prep Streak").description("Completed daily prep for 7 consecutive days").badgeIcon("FLAME").build());
        userAchRepo.save(UserAchievementEntity.builder().user(student).achievement(ach).build());
        notifRepo.save(NotificationEntity.builder().user(student).title("Placement Mock Test Open").message("Attempt Campus Placement Full Mock Assessment before Friday 6 PM.").category("EXAM_REMINDER").build());
        annRepo.save(AnnouncementEntity.builder().title("2027 Batch Placement Drive Readiness").content("Complete 2 Java coding challenges and update your ATS_PRO resume before coordinator review.").createdBy("coordinator@skillforge.demo").build());
        auditRepo.save(AuditLogEntity.builder().actorUsername("system@skillforge.demo").action("INITIAL_SEED").entityType("SYSTEM").entityId("SKILLFORGE").details("Seeded 4 roles, 2 exams, 10 questions, 5 coding problems, 6 interview questions, resumes & leaderboards").ipAddress("127.0.0.1").build());
        System.out.println("[SkillForge Seed] Seeded 4 role accounts, peer leaderboards, exams, coding challenges, interview bank, and resumes.");
    }

    private UserEntity saveUser(String name, String email, String hash, RoleEntity role) {
        return userRepo.save(UserEntity.builder().fullName(name).email(email).passwordHash(hash).active(true).emailVerified(true).roles(Set.of(role)).build());
    }
}
