package com.skillforge.service;

import com.skillforge.dto.SkillForgeDtos.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface AssessmentAndCodingService {
    List<QuestionCategoryDto> listCategories();
    Long createQuestion(CreateQuestionRequest request);
    List<ExamSummaryDto> listExaminations();
    ExamSummaryDto createExamination(CreateExamRequest request);
    ExamAttemptViewDto startAttempt(Long examId);
    void saveAnswer(Long attemptId, SaveAnswerRequest request);
    ExamResultDto submitAttempt(Long attemptId, boolean autoSubmitted);
    ExamResultDto getAttemptResult(Long attemptId);
    List<ExamResultDto> listMyExamResults();
    Page<CodingProblemDto> listCodingProblems(String topic, String difficulty, Pageable pageable);
    CodingProblemDto createCodingProblem(CreateCodingProblemRequest request);
    CodingSubmissionDto submitCode(CodeSubmitRequest request);
    List<CodingSubmissionDto> listMySubmissions();
}
