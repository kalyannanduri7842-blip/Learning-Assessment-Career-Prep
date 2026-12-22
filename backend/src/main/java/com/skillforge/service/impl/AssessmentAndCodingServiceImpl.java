package com.skillforge.service.impl;

import com.skillforge.dto.SkillForgeDtos.*;
import com.skillforge.entity.ExamEngineEntities.*;
import com.skillforge.entity.GamificationSystemEntities.*;
import com.skillforge.entity.IdentityProfileEntities.*;
import com.skillforge.entity.PracticeInterviewResumeEntities.*;
import com.skillforge.enums.*;
import com.skillforge.exception.SkillForgeExceptions.*;
import com.skillforge.mapper.SkillForgeMapper;
import com.skillforge.repository.SkillForgeRepositories.*;
import com.skillforge.service.AssessmentAndCodingService;
import com.skillforge.util.AuditHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
@Transactional
public class AssessmentAndCodingServiceImpl implements AssessmentAndCodingService {
    private final QuestionCategoryRepo categoryRepo;
    private final QuestionRepo questionRepo;
    private final ExaminationRepo examRepo;
    private final ExamQuestionRepo examQuestionRepo;
    private final ExamAttemptRepo attemptRepo;
    private final StudentAnswerRepo answerRepo;
    private final ExamResultRepo resultRepo;
    private final CodingProblemRepo codingRepo;
    private final TestCaseRepo testCaseRepo;
    private final CodingSubmissionRepo submissionRepo;
    private final UserRepo userRepo;
    private final StudentProfileRepo studentRepo;
    private final LeaderboardRepo leaderboardRepo;
    private final PointLedgerRepo pointLedgerRepo;
    private final NotificationRepo notifRepo;
    private final CodeExecutionAdapter codeAdapter;
    private final AuditHelper auditHelper;

    private UserEntity currentUser() {
        return userRepo.findByEmail(auditHelper.currentUsername())
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<QuestionCategoryDto> listCategories() {
        return categoryRepo.findAll().stream()
            .map(c -> new QuestionCategoryDto(c.getId(), c.getCode(), c.getName(), c.getDomainType())).toList();
    }

    @Override
    public Long createQuestion(CreateQuestionRequest req) {
        QuestionCategoryEntity cat = categoryRepo.findById(req.categoryId()).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        QuestionEntity saved = questionRepo.save(QuestionEntity.builder()
            .category(cat).prompt(req.prompt()).optionA(req.optionA()).optionB(req.optionB())
            .optionC(req.optionC()).optionD(req.optionD()).correctOption(req.correctOption().toUpperCase())
            .explanation(req.explanation()).difficulty(req.difficulty()).createdBy(auditHelper.currentUsername()).build());
        auditHelper.record("CREATE_QUESTION", "QUESTION", saved.getId().toString(), "Category=" + cat.getCode());
        return saved.getId();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ExamSummaryDto> listExaminations() {
        return examRepo.findAll().stream().map(ex -> new ExamSummaryDto(
            ex.getId(), ex.getExamCode(), ex.getTitle(), ex.getCategory().getName(),
            ex.getDurationMinutes(), ex.getMarksPerQuestion(), ex.getNegativeMarkPerWrong(),
            examQuestionRepo.findByExaminationId(ex.getId()).size(), ex.getPublished()
        )).toList();
    }

    @Override
    public ExamSummaryDto createExamination(CreateExamRequest req) {
        if (examRepo.existsByExamCode(req.examCode())) {
            throw new ConflictException("Exam code already exists: " + req.examCode());
        }
        QuestionCategoryEntity cat = categoryRepo.findById(req.categoryId()).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        ExaminationEntity ex = examRepo.save(ExaminationEntity.builder()
            .examCode(req.examCode()).title(req.title()).category(cat)
            .durationMinutes(req.durationMinutes()).marksPerQuestion(req.marksPerQuestion())
            .negativeMarkPerWrong(req.negativeMarkPerWrong()).createdBy(auditHelper.currentUsername()).build());
        for (Long qId : req.questionIds()) {
            QuestionEntity q = questionRepo.findById(qId).orElseThrow(() -> new ResourceNotFoundException("Question not found: " + qId));
            examQuestionRepo.save(ExamQuestionEntity.builder().examination(ex).question(q).build());
        }
        auditHelper.record("CREATE_EXAM", "EXAMINATION", ex.getId().toString(), ex.getExamCode());
        return new ExamSummaryDto(ex.getId(), ex.getExamCode(), ex.getTitle(), cat.getName(), ex.getDurationMinutes(), ex.getMarksPerQuestion(), ex.getNegativeMarkPerWrong(), req.questionIds().size(), true);
    }

    @Override
    public ExamAttemptViewDto startAttempt(Long examId) {
        UserEntity user = currentUser();
        ExaminationEntity ex = examRepo.findById(examId).orElseThrow(() -> new ResourceNotFoundException("Examination not found"));
        List<ExamQuestionEntity> eqs = new ArrayList<>(examQuestionRepo.findByExaminationId(examId));
        if (Boolean.TRUE.equals(ex.getRandomizeQuestions())) {
            Collections.shuffle(eqs);
        }
        LocalDateTime now = LocalDateTime.now();
        ExamAttemptEntity attempt = attemptRepo.save(ExamAttemptEntity.builder()
            .examination(ex).user(user).startedAt(now).expiresAt(now.plusMinutes(ex.getDurationMinutes()))
            .status(AttemptStatus.IN_PROGRESS).build());

        List<AttemptQuestionDto> sanitizedQuestions = new ArrayList<>();
        for (ExamQuestionEntity eq : eqs) {
            QuestionEntity q = eq.getQuestion();
            answerRepo.save(StudentAnswerEntity.builder().attempt(attempt).question(q).markedForReview(false).build());
            // Note: correctOption & explanation deliberately NEVER mapped to AttemptQuestionDto!
            sanitizedQuestions.add(new AttemptQuestionDto(q.getId(), q.getPrompt(), q.getOptionA(), q.getOptionB(), q.getOptionC(), q.getOptionD(), q.getDifficulty(), null, false));
        }
        return new ExamAttemptViewDto(attempt.getId(), ex.getId(), ex.getTitle(), attempt.getStatus(), attempt.getStartedAt(), attempt.getExpiresAt(), sanitizedQuestions);
    }

    @Override
    public void saveAnswer(Long attemptId, SaveAnswerRequest req) {
        ExamAttemptEntity attempt = attemptRepo.findById(attemptId).orElseThrow(() -> new ResourceNotFoundException("Attempt not found"));
        if (!attempt.getUser().getId().equals(currentUser().getId())) {
            throw new ForbiddenOperationException("Cannot modify another student's exam attempt");
        }
        if (attempt.getStatus() != AttemptStatus.IN_PROGRESS) {
            throw new ConflictException("Exam attempt is already submitted");
        }
        if (LocalDateTime.now().isAfter(attempt.getExpiresAt())) {
            submitAttempt(attemptId, true);
            throw new BadRequestException("Examination timer expired; attempt auto-submitted");
        }
        StudentAnswerEntity ans = answerRepo.findByAttemptIdAndQuestionId(attemptId, req.questionId())
            .orElseThrow(() -> new ResourceNotFoundException("Question not part of this attempt"));
        ans.setSelectedOption(req.selectedOption());
        if (req.markedForReview() != null) ans.setMarkedForReview(req.markedForReview());
        answerRepo.save(ans);
    }

    @Override
    public ExamResultDto submitAttempt(Long attemptId, boolean autoSubmitted) {
        ExamAttemptEntity attempt = attemptRepo.findById(attemptId).orElseThrow(() -> new ResourceNotFoundException("Attempt not found"));
        if (attempt.getStatus() != AttemptStatus.IN_PROGRESS) {
            return getAttemptResult(attemptId);
        }
        attempt.setSubmittedAt(LocalDateTime.now());
        attempt.setStatus(autoSubmitted ? AttemptStatus.AUTO_SUBMITTED : AttemptStatus.SUBMITTED);
        attemptRepo.save(attempt);

        List<StudentAnswerEntity> answers = answerRepo.findByAttemptId(attemptId);
        ExaminationEntity ex = attempt.getExamination();
        int correct = 0;
        int wrong = 0;
        List<ReviewQuestionDto> review = new ArrayList<>();
        for (StudentAnswerEntity ans : answers) {
            QuestionEntity q = ans.getQuestion();
            boolean isCorrect = ans.getSelectedOption() != null && ans.getSelectedOption().equalsIgnoreCase(q.getCorrectOption());
            if (ans.getSelectedOption() != null && !ans.getSelectedOption().isBlank()) {
                if (isCorrect) correct++; else wrong++;
            }
            review.add(new ReviewQuestionDto(q.getId(), q.getPrompt(), ans.getSelectedOption(), q.getCorrectOption(), q.getExplanation(), isCorrect));
        }

        BigDecimal rawScore = ex.getMarksPerQuestion().multiply(BigDecimal.valueOf(correct))
            .subtract(ex.getNegativeMarkPerWrong().multiply(BigDecimal.valueOf(wrong)));
        if (rawScore.compareTo(BigDecimal.ZERO) < 0) rawScore = BigDecimal.ZERO;
        BigDecimal maxScore = ex.getMarksPerQuestion().multiply(BigDecimal.valueOf(answers.size()));
        BigDecimal accuracy = answers.isEmpty() ? BigDecimal.ZERO
            : BigDecimal.valueOf(correct * 100.0).divide(BigDecimal.valueOf(answers.size()), 2, RoundingMode.HALF_UP);

        ExamResultEntity res = resultRepo.save(ExamResultEntity.builder()
            .attempt(attempt).totalQuestions(answers.size()).correctCount(correct).wrongCount(wrong)
            .score(rawScore).maxScore(maxScore).accuracyPercent(accuracy).build());

        awardUniquePoints(attempt.getUser(), "EXAM_ATTEMPT", attemptId, Math.max(10, correct * 10));
        notifRepo.save(NotificationEntity.builder()
            .user(attempt.getUser()).title("Exam Evaluated: " + ex.getTitle())
            .message("Score " + rawScore + "/" + maxScore + " (" + accuracy + "% accuracy)").category("EXAM_RESULT").build());

        return new ExamResultDto(attemptId, ex.getTitle(), attempt.getStatus(), res.getTotalQuestions(), res.getCorrectCount(), res.getWrongCount(), res.getScore(), res.getMaxScore(), res.getAccuracyPercent(), res.getEvaluatedAt(), review);
    }

    @Override
    @Transactional(readOnly = true)
    public ExamResultDto getAttemptResult(Long attemptId) {
        ExamAttemptEntity attempt = attemptRepo.findById(attemptId).orElseThrow(() -> new ResourceNotFoundException("Attempt not found"));
        if (attempt.getStatus() == AttemptStatus.IN_PROGRESS) {
            throw new ForbiddenOperationException("Answer keys and results cannot be viewed before exam submission");
        }
        ExamResultEntity res = resultRepo.findByAttemptId(attemptId).orElseThrow(() -> new ResourceNotFoundException("Result missing"));
        List<ReviewQuestionDto> review = answerRepo.findByAttemptId(attemptId).stream()
            .map(a -> new ReviewQuestionDto(
                a.getQuestion().getId(), a.getQuestion().getPrompt(), a.getSelectedOption(),
                a.getQuestion().getCorrectOption(), a.getQuestion().getExplanation(),
                a.getSelectedOption() != null && a.getSelectedOption().equalsIgnoreCase(a.getQuestion().getCorrectOption())
            )).toList();
        return new ExamResultDto(attemptId, attempt.getExamination().getTitle(), attempt.getStatus(), res.getTotalQuestions(), res.getCorrectCount(), res.getWrongCount(), res.getScore(), res.getMaxScore(), res.getAccuracyPercent(), res.getEvaluatedAt(), review);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ExamResultDto> listMyExamResults() {
        UserEntity u = currentUser();
        return resultRepo.findByAttemptUserId(u.getId()).stream()
            .map(r -> getAttemptResult(r.getAttempt().getId())).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CodingProblemDto> listCodingProblems(String topic, String difficulty, Pageable pageable) {
        UserEntity u = currentUser();
        Set<Long> solvedIds = new HashSet<>();
        for (CodingSubmissionEntity s : submissionRepo.findByUserIdOrderBySubmittedAtDesc(u.getId())) {
            if ("ACCEPTED".equals(s.getVerdict())) solvedIds.add(s.getCodingProblem().getId());
        }
        return codingRepo.findAll(pageable).map(p -> new CodingProblemDto(
            p.getId(), p.getProblemCode(), p.getTitle(), p.getLanguage(), p.getDifficulty(),
            p.getTopic(), p.getDescription(), p.getSampleInput(), p.getSampleOutput(), p.getStarterCode(),
            solvedIds.contains(p.getId())
        ));
    }

    @Override
    public CodingProblemDto createCodingProblem(CreateCodingProblemRequest req) {
        CodingProblemEntity p = codingRepo.save(CodingProblemEntity.builder()
            .problemCode(req.problemCode()).title(req.title()).language(req.language())
            .difficulty(req.difficulty()).topic(req.topic()).description(req.description())
            .sampleInput(req.sampleInput()).sampleOutput(req.sampleOutput()).starterCode(req.starterCode()).build());
        testCaseRepo.save(TestCaseEntity.builder()
            .codingProblem(p).inputData(req.sampleInput() != null ? req.sampleInput() : "input")
            .expectedOutput(req.expectedTestOutput()).isSample(true).build());
        return new CodingProblemDto(p.getId(), p.getProblemCode(), p.getTitle(), p.getLanguage(), p.getDifficulty(), p.getTopic(), p.getDescription(), p.getSampleInput(), p.getSampleOutput(), p.getStarterCode(), false);
    }

    @Override
    public CodingSubmissionDto submitCode(CodeSubmitRequest req) {
        UserEntity u = currentUser();
        CodingProblemEntity p = codingRepo.findById(req.problemId()).orElseThrow(() -> new ResourceNotFoundException("Problem not found"));
        List<TestCaseEntity> cases = testCaseRepo.findByCodingProblemId(p.getId());
        CodeExecutionAdapter.SandboxResult sb = codeAdapter.evaluate(p, req.language(), req.sourceCode(), cases);

        CodingSubmissionEntity sub = submissionRepo.save(CodingSubmissionEntity.builder()
            .codingProblem(p).user(u).language(req.language()).sourceCode(req.sourceCode())
            .verdict(sb.verdict()).passedCases(sb.passedCases()).totalCases(sb.totalCases())
            .executionMs(sb.executionMs()).build());

        if ("ACCEPTED".equals(sb.verdict())) {
            int pts = p.getDifficulty() == DifficultyLevel.HARD ? 50 : (p.getDifficulty() == DifficultyLevel.MEDIUM ? 30 : 20);
            awardUniquePoints(u, "CODING_PROBLEM", p.getId(), pts);
        }
        return SkillForgeMapper.toSubmissionDto(sub);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CodingSubmissionDto> listMySubmissions() {
        return submissionRepo.findByUserIdOrderBySubmittedAtDesc(currentUser().getId()).stream()
            .map(SkillForgeMapper::toSubmissionDto).toList();
    }

    private void awardUniquePoints(UserEntity user, String sourceType, Long entityId, int points) {
        // Strict anti-duplicate points check via PointLedger!
        if (pointLedgerRepo.existsByUserIdAndSourceTypeAndSourceEntityId(user.getId(), sourceType, entityId)) {
            return;
        }
        pointLedgerRepo.save(PointLedgerEntity.builder()
            .user(user).sourceType(sourceType).sourceEntityId(entityId).pointsAwarded(points).build());

        studentRepo.findByUserId(user.getId()).ifPresent(sp -> {
            sp.setTotalPoints(sp.getTotalPoints() + points);
            sp.setDailyStreak(Math.max(1, sp.getDailyStreak()));
            studentRepo.save(sp);
        });
        leaderboardRepo.findByUserId(user.getId()).ifPresent(lb -> {
            lb.setTotalPoints(lb.getTotalPoints() + points);
            lb.setWeeklyPoints(lb.getWeeklyPoints() + points);
            lb.setMonthlyPoints(lb.getMonthlyPoints() + points);
            leaderboardRepo.save(lb);
        });
    }
}
