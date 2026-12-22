import { qpsBandwidthCalcCurriculumBank, evaluateQpsBandwidthCalcMastery, scoreQpsBandwidthCalcPeakMultiplier3xSignal } from '../../curriculum/designwhiteboard/qps-bandwidth-calc';
import { topologyDagCheckerCurriculumBank, evaluateTopologyDagCheckerMastery, scoreTopologyDagCheckerSpofDetectEdgeSignal } from '../../curriculum/designwhiteboard/topology-dag-checker';
import { slaAvailabilityMathCurriculumBank, evaluateSlaAvailabilityMathMastery, scoreSlaAvailabilityMathSerialChainNinesSignal } from '../../curriculum/designwhiteboard/sla-availability-math';
import { schemaAccessMatcherCurriculumBank, evaluateSchemaAccessMatcherMastery, scoreSchemaAccessMatcherWideColumnPartitionSignal } from '../../curriculum/designwhiteboard/schema-access-matcher';
import { costTcoEstimatorCurriculumBank, evaluateCostTcoEstimatorMastery, scoreCostTcoEstimatorComputeVcpuFleetSignal } from '../../curriculum/designwhiteboard/cost-tco-estimator';

describe('SkillForge designwhiteboard curriculum modules', () => {
  it('evaluates QpsBandwidthCalc mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of qpsBandwidthCalcCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateQpsBandwidthCalcMastery(scores);
    expect(passed.totalNodes).toBe(qpsBandwidthCalcCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = qpsBandwidthCalcCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateQpsBandwidthCalcMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreQpsBandwidthCalcPeakMultiplier3xSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates TopologyDagChecker mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of topologyDagCheckerCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateTopologyDagCheckerMastery(scores);
    expect(passed.totalNodes).toBe(topologyDagCheckerCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = topologyDagCheckerCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateTopologyDagCheckerMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreTopologyDagCheckerSpofDetectEdgeSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates SlaAvailabilityMath mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of slaAvailabilityMathCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateSlaAvailabilityMathMastery(scores);
    expect(passed.totalNodes).toBe(slaAvailabilityMathCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = slaAvailabilityMathCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateSlaAvailabilityMathMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreSlaAvailabilityMathSerialChainNinesSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates SchemaAccessMatcher mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of schemaAccessMatcherCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateSchemaAccessMatcherMastery(scores);
    expect(passed.totalNodes).toBe(schemaAccessMatcherCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = schemaAccessMatcherCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateSchemaAccessMatcherMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreSchemaAccessMatcherWideColumnPartitionSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates CostTcoEstimator mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of costTcoEstimatorCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateCostTcoEstimatorMastery(scores);
    expect(passed.totalNodes).toBe(costTcoEstimatorCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = costTcoEstimatorCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateCostTcoEstimatorMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreCostTcoEstimatorComputeVcpuFleetSignal(95, 100, 1)).toBeLessThan(95);
  });
});
