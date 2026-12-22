import { totalCompRsuVestCurriculumBank, evaluateTotalCompRsuVestMastery, scoreTotalCompRsuVestCliffOneYearPctSignal } from '../../curriculum/companytracks/total-comp-rsu-vest';
import { colPppCityAdjustCurriculumBank, evaluateColPppCityAdjustMastery, scoreColPppCityAdjustHousingIndexMultSignal } from '../../curriculum/companytracks/col-ppp-city-adjust';
import { negotiationBatnaSimCurriculumBank, evaluateNegotiationBatnaSimMastery, scoreNegotiationBatnaSimCompetingOfferRefSignal } from '../../curriculum/companytracks/negotiation-batna-sim';
import { companyLoopBlueprintCurriculumBank, evaluateCompanyLoopBlueprintMastery, scoreCompanyLoopBlueprintBarRaiserWeightSignal } from '../../curriculum/companytracks/company-loop-blueprint';
import { ninetyDayRampPlanCurriculumBank, evaluateNinetyDayRampPlanMastery, scoreNinetyDayRampPlanWeek1EnvOnboardSignal } from '../../curriculum/companytracks/ninety-day-ramp-plan';

describe('SkillForge companytracks curriculum modules', () => {
  it('evaluates TotalCompRsuVest mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of totalCompRsuVestCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateTotalCompRsuVestMastery(scores);
    expect(passed.totalNodes).toBe(totalCompRsuVestCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = totalCompRsuVestCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateTotalCompRsuVestMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreTotalCompRsuVestCliffOneYearPctSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates ColPppCityAdjust mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of colPppCityAdjustCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateColPppCityAdjustMastery(scores);
    expect(passed.totalNodes).toBe(colPppCityAdjustCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = colPppCityAdjustCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateColPppCityAdjustMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreColPppCityAdjustHousingIndexMultSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates NegotiationBatnaSim mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of negotiationBatnaSimCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateNegotiationBatnaSimMastery(scores);
    expect(passed.totalNodes).toBe(negotiationBatnaSimCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = negotiationBatnaSimCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateNegotiationBatnaSimMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreNegotiationBatnaSimCompetingOfferRefSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates CompanyLoopBlueprint mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of companyLoopBlueprintCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateCompanyLoopBlueprintMastery(scores);
    expect(passed.totalNodes).toBe(companyLoopBlueprintCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = companyLoopBlueprintCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateCompanyLoopBlueprintMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreCompanyLoopBlueprintBarRaiserWeightSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates NinetyDayRampPlan mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of ninetyDayRampPlanCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateNinetyDayRampPlanMastery(scores);
    expect(passed.totalNodes).toBe(ninetyDayRampPlanCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = ninetyDayRampPlanCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateNinetyDayRampPlanMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreNinetyDayRampPlanWeek1EnvOnboardSignal(95, 100, 1)).toBeLessThan(95);
  });
});
