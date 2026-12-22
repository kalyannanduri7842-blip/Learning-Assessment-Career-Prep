import { atsTfidfBm25MatchCurriculumBank, evaluateAtsTfidfBm25MatchMastery, scoreAtsTfidfBm25MatchNgramSkillStemSignal } from '../../curriculum/atsoptimization/ats-tfidf-bm25-match';
import { xyzImpactBulletLintCurriculumBank, evaluateXyzImpactBulletLintMastery, scoreXyzImpactBulletLintMetricDeltaPctSignal } from '../../curriculum/atsoptimization/xyz-impact-bullet-lint';
import { resumeLayoutParserCurriculumBank, evaluateResumeLayoutParserMastery, scoreResumeLayoutParserTwoColumnOrderSignal } from '../../curriculum/atsoptimization/resume-layout-parser';
import { roleLevelCalibrationCurriculumBank, evaluateRoleLevelCalibrationMastery, scoreRoleLevelCalibrationL5SeniorAmbiguitySignal } from '../../curriculum/atsoptimization/role-level-calibration';
import { projectDepthVerifierCurriculumBank, evaluateProjectDepthVerifierMastery, scoreProjectDepthVerifierTradeoffRationaleSignal } from '../../curriculum/atsoptimization/project-depth-verifier';

describe('SkillForge atsoptimization curriculum modules', () => {
  it('evaluates AtsTfidfBm25Match mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of atsTfidfBm25MatchCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateAtsTfidfBm25MatchMastery(scores);
    expect(passed.totalNodes).toBe(atsTfidfBm25MatchCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = atsTfidfBm25MatchCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateAtsTfidfBm25MatchMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreAtsTfidfBm25MatchNgramSkillStemSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates XyzImpactBulletLint mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of xyzImpactBulletLintCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateXyzImpactBulletLintMastery(scores);
    expect(passed.totalNodes).toBe(xyzImpactBulletLintCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = xyzImpactBulletLintCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateXyzImpactBulletLintMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreXyzImpactBulletLintMetricDeltaPctSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates ResumeLayoutParser mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of resumeLayoutParserCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateResumeLayoutParserMastery(scores);
    expect(passed.totalNodes).toBe(resumeLayoutParserCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = resumeLayoutParserCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateResumeLayoutParserMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreResumeLayoutParserTwoColumnOrderSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates RoleLevelCalibration mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of roleLevelCalibrationCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateRoleLevelCalibrationMastery(scores);
    expect(passed.totalNodes).toBe(roleLevelCalibrationCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = roleLevelCalibrationCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateRoleLevelCalibrationMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreRoleLevelCalibrationL5SeniorAmbiguitySignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates ProjectDepthVerifier mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of projectDepthVerifierCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateProjectDepthVerifierMastery(scores);
    expect(passed.totalNodes).toBe(projectDepthVerifierCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = projectDepthVerifierCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateProjectDepthVerifierMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreProjectDepthVerifierTradeoffRationaleSignal(95, 100, 1)).toBeLessThan(95);
  });
});
