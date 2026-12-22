import { offerReadinessProbCurriculumBank, evaluateOfferReadinessProbMastery, scoreOfferReadinessProbLogisticCalibrationSignal } from '../../curriculum/careeranalytics/offer-readiness-prob';
import { funnelDropoffCohortCurriculumBank, evaluateFunnelDropoffCohortMastery, scoreFunnelDropoffCohortStageHazardRateSignal } from '../../curriculum/careeranalytics/funnel-dropoff-cohort';
import { peerBenchmarkNormsCurriculumBank, evaluatePeerBenchmarkNormsMastery, scorePeerBenchmarkNormsZScorePercentileSignal } from '../../curriculum/careeranalytics/peer-benchmark-norms';
import { proctorIntegritySigCurriculumBank, evaluateProctorIntegritySigMastery, scoreProctorIntegritySigPasteBurstRatioSignal } from '../../curriculum/careeranalytics/proctor-integrity-sig';
import { mentorRoiAttributionCurriculumBank, evaluateMentorRoiAttributionMastery, scoreMentorRoiAttributionUpliftPropensitySignal } from '../../curriculum/careeranalytics/mentor-roi-attribution';

describe('SkillForge careeranalytics curriculum modules', () => {
  it('evaluates OfferReadinessProb mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of offerReadinessProbCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateOfferReadinessProbMastery(scores);
    expect(passed.totalNodes).toBe(offerReadinessProbCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = offerReadinessProbCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateOfferReadinessProbMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreOfferReadinessProbLogisticCalibrationSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates FunnelDropoffCohort mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of funnelDropoffCohortCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateFunnelDropoffCohortMastery(scores);
    expect(passed.totalNodes).toBe(funnelDropoffCohortCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = funnelDropoffCohortCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateFunnelDropoffCohortMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreFunnelDropoffCohortStageHazardRateSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates PeerBenchmarkNorms mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of peerBenchmarkNormsCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluatePeerBenchmarkNormsMastery(scores);
    expect(passed.totalNodes).toBe(peerBenchmarkNormsCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = peerBenchmarkNormsCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluatePeerBenchmarkNormsMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scorePeerBenchmarkNormsZScorePercentileSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates ProctorIntegritySig mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of proctorIntegritySigCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateProctorIntegritySigMastery(scores);
    expect(passed.totalNodes).toBe(proctorIntegritySigCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = proctorIntegritySigCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateProctorIntegritySigMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreProctorIntegritySigPasteBurstRatioSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates MentorRoiAttribution mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of mentorRoiAttributionCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateMentorRoiAttributionMastery(scores);
    expect(passed.totalNodes).toBe(mentorRoiAttributionCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = mentorRoiAttributionCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateMentorRoiAttributionMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreMentorRoiAttributionUpliftPropensitySignal(95, 100, 1)).toBeLessThan(95);
  });
});
