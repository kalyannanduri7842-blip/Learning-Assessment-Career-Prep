import { fsrsSpacedRepetitionCurriculumBank, evaluateFsrsSpacedRepetitionMastery, scoreFsrsSpacedRepetitionMemoryStabilitySignal } from '../../curriculum/adaptiveengine/fsrs-spaced-repetition';
import { irtThetaCalibrationCurriculumBank, evaluateIrtThetaCalibrationMastery, scoreIrtThetaCalibrationItemDiscriminationSignal } from '../../curriculum/adaptiveengine/irt-theta-calibration';
import { bktKnowledgeTracerCurriculumBank, evaluateBktKnowledgeTracerMastery, scoreBktKnowledgeTracerPriorMasteryP0Signal } from '../../curriculum/adaptiveengine/bkt-knowledge-tracer';
import { skillRadarGapMapCurriculumBank, evaluateSkillRadarGapMapMastery, scoreSkillRadarGapMapTargetJdVectorSignal } from '../../curriculum/adaptiveengine/skill-radar-gap-map';
import { microDrillComposerCurriculumBank, evaluateMicroDrillComposerMastery, scoreMicroDrillComposerTwentyMinSprintSignal } from '../../curriculum/adaptiveengine/micro-drill-composer';

describe('SkillForge adaptiveengine curriculum modules', () => {
  it('evaluates FsrsSpacedRepetition mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of fsrsSpacedRepetitionCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateFsrsSpacedRepetitionMastery(scores);
    expect(passed.totalNodes).toBe(fsrsSpacedRepetitionCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = fsrsSpacedRepetitionCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateFsrsSpacedRepetitionMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreFsrsSpacedRepetitionMemoryStabilitySignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates IrtThetaCalibration mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of irtThetaCalibrationCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateIrtThetaCalibrationMastery(scores);
    expect(passed.totalNodes).toBe(irtThetaCalibrationCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = irtThetaCalibrationCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateIrtThetaCalibrationMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreIrtThetaCalibrationItemDiscriminationSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates BktKnowledgeTracer mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of bktKnowledgeTracerCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateBktKnowledgeTracerMastery(scores);
    expect(passed.totalNodes).toBe(bktKnowledgeTracerCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = bktKnowledgeTracerCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateBktKnowledgeTracerMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreBktKnowledgeTracerPriorMasteryP0Signal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates SkillRadarGapMap mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of skillRadarGapMapCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateSkillRadarGapMapMastery(scores);
    expect(passed.totalNodes).toBe(skillRadarGapMapCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = skillRadarGapMapCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateSkillRadarGapMapMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreSkillRadarGapMapTargetJdVectorSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates MicroDrillComposer mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of microDrillComposerCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateMicroDrillComposerMastery(scores);
    expect(passed.totalNodes).toBe(microDrillComposerCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = microDrillComposerCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateMicroDrillComposerMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreMicroDrillComposerTwentyMinSprintSignal(95, 100, 1)).toBeLessThan(95);
  });
});
