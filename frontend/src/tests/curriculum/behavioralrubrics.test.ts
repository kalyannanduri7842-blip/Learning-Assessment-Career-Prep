import { starSignalClassifierCurriculumBank, evaluateStarSignalClassifierMastery, scoreStarSignalClassifierSituationConciseSignal } from '../../curriculum/behavioralrubrics/star-signal-classifier';
import { conflictDisagreeProbeCurriculumBank, evaluateConflictDisagreeProbeMastery, scoreConflictDisagreeProbeDataDrivenPushbackSignal } from '../../curriculum/behavioralrubrics/conflict-disagree-probe';
import { ownershipAmbiguityCurriculumBank, evaluateOwnershipAmbiguityMastery, scoreOwnershipAmbiguityUnownedGapPickupSignal } from '../../curriculum/behavioralrubrics/ownership-ambiguity';
import { codingCollabSignalsCurriculumBank, evaluateCodingCollabSignalsMastery, scoreCodingCollabSignalsClarifyingConstraintsSignal } from '../../curriculum/behavioralrubrics/coding-collab-signals';
import { mockDebriefCoachingCurriculumBank, evaluateMockDebriefCoachingMastery, scoreMockDebriefCoachingFillerWordCadenceSignal } from '../../curriculum/behavioralrubrics/mock-debrief-coaching';

describe('SkillForge behavioralrubrics curriculum modules', () => {
  it('evaluates StarSignalClassifier mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of starSignalClassifierCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateStarSignalClassifierMastery(scores);
    expect(passed.totalNodes).toBe(starSignalClassifierCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = starSignalClassifierCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateStarSignalClassifierMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreStarSignalClassifierSituationConciseSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates ConflictDisagreeProbe mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of conflictDisagreeProbeCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateConflictDisagreeProbeMastery(scores);
    expect(passed.totalNodes).toBe(conflictDisagreeProbeCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = conflictDisagreeProbeCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateConflictDisagreeProbeMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreConflictDisagreeProbeDataDrivenPushbackSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates OwnershipAmbiguity mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of ownershipAmbiguityCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateOwnershipAmbiguityMastery(scores);
    expect(passed.totalNodes).toBe(ownershipAmbiguityCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = ownershipAmbiguityCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateOwnershipAmbiguityMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreOwnershipAmbiguityUnownedGapPickupSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates CodingCollabSignals mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of codingCollabSignalsCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateCodingCollabSignalsMastery(scores);
    expect(passed.totalNodes).toBe(codingCollabSignalsCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = codingCollabSignalsCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateCodingCollabSignalsMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreCodingCollabSignalsClarifyingConstraintsSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates MockDebriefCoaching mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of mockDebriefCoachingCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateMockDebriefCoachingMastery(scores);
    expect(passed.totalNodes).toBe(mockDebriefCoachingCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = mockDebriefCoachingCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateMockDebriefCoachingMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreMockDebriefCoachingFillerWordCadenceSignal(95, 100, 1)).toBeLessThan(95);
  });
});
