import { monacoAstDiagnosticsCurriculumBank, evaluateMonacoAstDiagnosticsMastery, scoreMonacoAstDiagnosticsSyntaxTokenSpanSignal } from '../../curriculum/codingsandbox/monaco-ast-diagnostics';
import { bigoEmpiricalFitterCurriculumBank, evaluateBigoEmpiricalFitterMastery, scoreBigoEmpiricalFitterLoglogSlopeFitSignal } from '../../curriculum/codingsandbox/bigo-empirical-fitter';
import { testcaseVisualizerCurriculumBank, evaluateTestcaseVisualizerMastery, scoreTestcaseVisualizerGraphDagLayoutSignal } from '../../curriculum/codingsandbox/testcase-visualizer';
import { languageRuntimeShimCurriculumBank, evaluateLanguageRuntimeShimMastery, scoreLanguageRuntimeShimJava17HarnessSignal } from '../../curriculum/codingsandbox/language-runtime-shim';
import { submissionVerdictHudCurriculumBank, evaluateSubmissionVerdictHudMastery, scoreSubmissionVerdictHudAcPercentileRankSignal } from '../../curriculum/codingsandbox/submission-verdict-hud';

describe('SkillForge codingsandbox curriculum modules', () => {
  it('evaluates MonacoAstDiagnostics mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of monacoAstDiagnosticsCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateMonacoAstDiagnosticsMastery(scores);
    expect(passed.totalNodes).toBe(monacoAstDiagnosticsCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = monacoAstDiagnosticsCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateMonacoAstDiagnosticsMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreMonacoAstDiagnosticsSyntaxTokenSpanSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates BigoEmpiricalFitter mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of bigoEmpiricalFitterCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateBigoEmpiricalFitterMastery(scores);
    expect(passed.totalNodes).toBe(bigoEmpiricalFitterCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = bigoEmpiricalFitterCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateBigoEmpiricalFitterMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreBigoEmpiricalFitterLoglogSlopeFitSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates TestcaseVisualizer mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of testcaseVisualizerCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateTestcaseVisualizerMastery(scores);
    expect(passed.totalNodes).toBe(testcaseVisualizerCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = testcaseVisualizerCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateTestcaseVisualizerMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreTestcaseVisualizerGraphDagLayoutSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates LanguageRuntimeShim mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of languageRuntimeShimCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateLanguageRuntimeShimMastery(scores);
    expect(passed.totalNodes).toBe(languageRuntimeShimCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = languageRuntimeShimCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateLanguageRuntimeShimMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreLanguageRuntimeShimJava17HarnessSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates SubmissionVerdictHud mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of submissionVerdictHudCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateSubmissionVerdictHudMastery(scores);
    expect(passed.totalNodes).toBe(submissionVerdictHudCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = submissionVerdictHudCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateSubmissionVerdictHudMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreSubmissionVerdictHudAcPercentileRankSignal(95, 100, 1)).toBeLessThan(95);
  });
});
