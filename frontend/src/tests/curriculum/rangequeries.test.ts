import { segmentTreeLazyCurriculumBank, evaluateSegmentTreeLazyMastery, scoreSegmentTreeLazyLazyPropagationSignal } from '../../curriculum/rangequeries/segment-tree-lazy';
import { fenwickBinaryIndexCurriculumBank, evaluateFenwickBinaryIndexMastery, scoreFenwickBinaryIndexLsbBitJumpSignal } from '../../curriculum/rangequeries/fenwick-binary-index';
import { trieAhoCorasickCurriculumBank, evaluateTrieAhoCorasickMastery, scoreTrieAhoCorasickPrefixAutomatonSignal } from '../../curriculum/rangequeries/trie-aho-corasick';
import { sparseTableRmqCurriculumBank, evaluateSparseTableRmqMastery, scoreSparseTableRmqIdempotentOverlapSignal } from '../../curriculum/rangequeries/sparse-table-rmq';
import { balancedTreapSplitCurriculumBank, evaluateBalancedTreapSplitMastery, scoreBalancedTreapSplitRandomizedHeapSignal } from '../../curriculum/rangequeries/balanced-treap-split';

describe('SkillForge rangequeries curriculum modules', () => {
  it('evaluates SegmentTreeLazy mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of segmentTreeLazyCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateSegmentTreeLazyMastery(scores);
    expect(passed.totalNodes).toBe(segmentTreeLazyCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = segmentTreeLazyCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateSegmentTreeLazyMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreSegmentTreeLazyLazyPropagationSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates FenwickBinaryIndex mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of fenwickBinaryIndexCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateFenwickBinaryIndexMastery(scores);
    expect(passed.totalNodes).toBe(fenwickBinaryIndexCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = fenwickBinaryIndexCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateFenwickBinaryIndexMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreFenwickBinaryIndexLsbBitJumpSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates TrieAhoCorasick mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of trieAhoCorasickCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateTrieAhoCorasickMastery(scores);
    expect(passed.totalNodes).toBe(trieAhoCorasickCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = trieAhoCorasickCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateTrieAhoCorasickMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreTrieAhoCorasickPrefixAutomatonSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates SparseTableRmq mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of sparseTableRmqCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateSparseTableRmqMastery(scores);
    expect(passed.totalNodes).toBe(sparseTableRmqCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = sparseTableRmqCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateSparseTableRmqMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreSparseTableRmqIdempotentOverlapSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates BalancedTreapSplit mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of balancedTreapSplitCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateBalancedTreapSplitMastery(scores);
    expect(passed.totalNodes).toBe(balancedTreapSplitCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = balancedTreapSplitCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateBalancedTreapSplitMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreBalancedTreapSplitRandomizedHeapSignal(95, 100, 1)).toBeLessThan(95);
  });
});
