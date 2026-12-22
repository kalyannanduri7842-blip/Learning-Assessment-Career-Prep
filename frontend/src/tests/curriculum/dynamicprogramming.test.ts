import { knapsackCapacityCurriculumBank, evaluateKnapsackCapacityMastery, scoreKnapsackCapacityCapacityDpSignal } from '../../curriculum/dynamicprogramming/knapsack-capacity';
import { longestCommonSubseqCurriculumBank, evaluateLongestCommonSubseqMastery, scoreLongestCommonSubseqEditDistanceSignal } from '../../curriculum/dynamicprogramming/longest-common-subseq';
import { matrixChainOrderCurriculumBank, evaluateMatrixChainOrderMastery, scoreMatrixChainOrderIntervalDpSignal } from '../../curriculum/dynamicprogramming/matrix-chain-order';
import { treeRerootingDpCurriculumBank, evaluateTreeRerootingDpMastery, scoreTreeRerootingDpSubtreeMergeSignal } from '../../curriculum/dynamicprogramming/tree-rerooting-dp';
import { bitmaskTspTourCurriculumBank, evaluateBitmaskTspTourMastery, scoreBitmaskTspTourBitmaskStateSignal } from '../../curriculum/dynamicprogramming/bitmask-tsp-tour';

describe('SkillForge dynamicprogramming curriculum modules', () => {
  it('evaluates KnapsackCapacity mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of knapsackCapacityCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateKnapsackCapacityMastery(scores);
    expect(passed.totalNodes).toBe(knapsackCapacityCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = knapsackCapacityCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateKnapsackCapacityMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreKnapsackCapacityCapacityDpSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates LongestCommonSubseq mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of longestCommonSubseqCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateLongestCommonSubseqMastery(scores);
    expect(passed.totalNodes).toBe(longestCommonSubseqCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = longestCommonSubseqCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateLongestCommonSubseqMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreLongestCommonSubseqEditDistanceSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates MatrixChainOrder mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of matrixChainOrderCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateMatrixChainOrderMastery(scores);
    expect(passed.totalNodes).toBe(matrixChainOrderCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = matrixChainOrderCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateMatrixChainOrderMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreMatrixChainOrderIntervalDpSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates TreeRerootingDp mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of treeRerootingDpCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateTreeRerootingDpMastery(scores);
    expect(passed.totalNodes).toBe(treeRerootingDpCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = treeRerootingDpCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateTreeRerootingDpMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreTreeRerootingDpSubtreeMergeSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates BitmaskTspTour mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of bitmaskTspTourCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateBitmaskTspTourMastery(scores);
    expect(passed.totalNodes).toBe(bitmaskTspTourCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = bitmaskTspTourCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateBitmaskTspTourMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreBitmaskTspTourBitmaskStateSignal(95, 100, 1)).toBeLessThan(95);
  });
});
