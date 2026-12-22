import { pitestMutationKillCurriculumBank, evaluatePitestMutationKillMastery, scorePitestMutationKillBoundaryMutantSignal } from '../../curriculum/qualityengineering/pitest-mutation-kill';
import { pactConsumerContractCurriculumBank, evaluatePactConsumerContractMastery, scorePactConsumerContractSchemaEvolCompatSignal } from '../../curriculum/qualityengineering/pact-consumer-contract';
import { chaosFaultInjectionCurriculumBank, evaluateChaosFaultInjectionMastery, scoreChaosFaultInjectionSteadyStateHypothesisSignal } from '../../curriculum/qualityengineering/chaos-fault-injection';
import { propertyBasedFuzzCurriculumBank, evaluatePropertyBasedFuzzMastery, scorePropertyBasedFuzzShrinkMinimalCaseSignal } from '../../curriculum/qualityengineering/property-based-fuzz';
import { k6LoadTailLatencyCurriculumBank, evaluateK6LoadTailLatencyMastery, scoreK6LoadTailLatencyCoordinatedOmissionSignal } from '../../curriculum/qualityengineering/k6-load-tail-latency';

describe('SkillForge qualityengineering curriculum modules', () => {
  it('evaluates PitestMutationKill mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of pitestMutationKillCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluatePitestMutationKillMastery(scores);
    expect(passed.totalNodes).toBe(pitestMutationKillCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = pitestMutationKillCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluatePitestMutationKillMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scorePitestMutationKillBoundaryMutantSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates PactConsumerContract mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of pactConsumerContractCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluatePactConsumerContractMastery(scores);
    expect(passed.totalNodes).toBe(pactConsumerContractCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = pactConsumerContractCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluatePactConsumerContractMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scorePactConsumerContractSchemaEvolCompatSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates ChaosFaultInjection mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of chaosFaultInjectionCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateChaosFaultInjectionMastery(scores);
    expect(passed.totalNodes).toBe(chaosFaultInjectionCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = chaosFaultInjectionCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateChaosFaultInjectionMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreChaosFaultInjectionSteadyStateHypothesisSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates PropertyBasedFuzz mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of propertyBasedFuzzCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluatePropertyBasedFuzzMastery(scores);
    expect(passed.totalNodes).toBe(propertyBasedFuzzCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = propertyBasedFuzzCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluatePropertyBasedFuzzMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scorePropertyBasedFuzzShrinkMinimalCaseSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates K6LoadTailLatency mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of k6LoadTailLatencyCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateK6LoadTailLatencyMastery(scores);
    expect(passed.totalNodes).toBe(k6LoadTailLatencyCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = k6LoadTailLatencyCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateK6LoadTailLatencyMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreK6LoadTailLatencyCoordinatedOmissionSignal(95, 100, 1)).toBeLessThan(95);
  });
});
