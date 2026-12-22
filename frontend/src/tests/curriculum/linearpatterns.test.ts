import { monotonicStackSpanCurriculumBank, evaluateMonotonicStackSpanMastery, scoreMonotonicStackSpanNextGreaterSignal } from '../../curriculum/linearpatterns/monotonic-stack-span';
import { slidingWindowDequeCurriculumBank, evaluateSlidingWindowDequeMastery, scoreSlidingWindowDequeDequeMaxSignal } from '../../curriculum/linearpatterns/sliding-window-deque';
import { binarySearchAnswerCurriculumBank, evaluateBinarySearchAnswerMastery, scoreBinarySearchAnswerMonotonicPredicateSignal } from '../../curriculum/linearpatterns/binary-search-answer';
import { intervalSweepLineCurriculumBank, evaluateIntervalSweepLineMastery, scoreIntervalSweepLineMeetingRoomsSignal } from '../../curriculum/linearpatterns/interval-sweep-line';
import { greedyHeapScheduleCurriculumBank, evaluateGreedyHeapScheduleMastery, scoreGreedyHeapScheduleHuffmanMergeSignal } from '../../curriculum/linearpatterns/greedy-heap-schedule';

describe('SkillForge linearpatterns curriculum modules', () => {
  it('evaluates MonotonicStackSpan mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of monotonicStackSpanCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateMonotonicStackSpanMastery(scores);
    expect(passed.totalNodes).toBe(monotonicStackSpanCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = monotonicStackSpanCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateMonotonicStackSpanMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreMonotonicStackSpanNextGreaterSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates SlidingWindowDeque mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of slidingWindowDequeCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateSlidingWindowDequeMastery(scores);
    expect(passed.totalNodes).toBe(slidingWindowDequeCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = slidingWindowDequeCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateSlidingWindowDequeMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreSlidingWindowDequeDequeMaxSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates BinarySearchAnswer mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of binarySearchAnswerCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateBinarySearchAnswerMastery(scores);
    expect(passed.totalNodes).toBe(binarySearchAnswerCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = binarySearchAnswerCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateBinarySearchAnswerMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreBinarySearchAnswerMonotonicPredicateSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates IntervalSweepLine mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of intervalSweepLineCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateIntervalSweepLineMastery(scores);
    expect(passed.totalNodes).toBe(intervalSweepLineCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = intervalSweepLineCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateIntervalSweepLineMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreIntervalSweepLineMeetingRoomsSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates GreedyHeapSchedule mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of greedyHeapScheduleCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateGreedyHeapScheduleMastery(scores);
    expect(passed.totalNodes).toBe(greedyHeapScheduleCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = greedyHeapScheduleCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateGreedyHeapScheduleMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreGreedyHeapScheduleHuffmanMergeSignal(95, 100, 1)).toBeLessThan(95);
  });
});
