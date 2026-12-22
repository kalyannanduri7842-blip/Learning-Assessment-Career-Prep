import { eloContestRatingCurriculumBank, evaluateEloContestRatingMastery, scoreEloContestRatingKFactorDecaySignal } from '../../curriculum/gamification/elo-contest-rating';
import { streakFreezeShieldCurriculumBank, evaluateStreakFreezeShieldMastery, scoreStreakFreezeShieldTimezoneGraceUtcSignal } from '../../curriculum/gamification/streak-freeze-shield';
import { xpDiminishingCurveCurriculumBank, evaluateXpDiminishingCurveMastery, scoreXpDiminishingCurveFirstSolveBonusSignal } from '../../curriculum/gamification/xp-diminishing-curve';
import { verifiedSkillBadgeCurriculumBank, evaluateVerifiedSkillBadgeMastery, scoreVerifiedSkillBadgeProctoredScoreMinSignal } from '../../curriculum/gamification/verified-skill-badge';
import { cohortDuelBracketCurriculumBank, evaluateCohortDuelBracketMastery, scoreCohortDuelBracketSwissRoundPairSignal } from '../../curriculum/gamification/cohort-duel-bracket';

describe('SkillForge gamification curriculum modules', () => {
  it('evaluates EloContestRating mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of eloContestRatingCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateEloContestRatingMastery(scores);
    expect(passed.totalNodes).toBe(eloContestRatingCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = eloContestRatingCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateEloContestRatingMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreEloContestRatingKFactorDecaySignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates StreakFreezeShield mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of streakFreezeShieldCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateStreakFreezeShieldMastery(scores);
    expect(passed.totalNodes).toBe(streakFreezeShieldCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = streakFreezeShieldCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateStreakFreezeShieldMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreStreakFreezeShieldTimezoneGraceUtcSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates XpDiminishingCurve mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of xpDiminishingCurveCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateXpDiminishingCurveMastery(scores);
    expect(passed.totalNodes).toBe(xpDiminishingCurveCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = xpDiminishingCurveCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateXpDiminishingCurveMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreXpDiminishingCurveFirstSolveBonusSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates VerifiedSkillBadge mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of verifiedSkillBadgeCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateVerifiedSkillBadgeMastery(scores);
    expect(passed.totalNodes).toBe(verifiedSkillBadgeCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = verifiedSkillBadgeCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateVerifiedSkillBadgeMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreVerifiedSkillBadgeProctoredScoreMinSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates CohortDuelBracket mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of cohortDuelBracketCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateCohortDuelBracketMastery(scores);
    expect(passed.totalNodes).toBe(cohortDuelBracketCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = cohortDuelBracketCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateCohortDuelBracketMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreCohortDuelBracketSwissRoundPairSignal(95, 100, 1)).toBeLessThan(95);
  });
});
