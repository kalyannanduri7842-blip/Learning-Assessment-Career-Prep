import { virtualThreadPinningCurriculumBank, evaluateVirtualThreadPinningMastery, scoreVirtualThreadPinningCarrierPoolPinSignal } from '../../curriculum/javaconcurrency/virtual-thread-pinning';
import { lockfreeCasAbaCurriculumBank, evaluateLockfreeCasAbaMastery, scoreLockfreeCasAbaAtomicStampedSignal } from '../../curriculum/javaconcurrency/lockfree-cas-aba';
import { completableDagAsyncCurriculumBank, evaluateCompletableDagAsyncMastery, scoreCompletableDagAsyncThenComposeFlatSignal } from '../../curriculum/javaconcurrency/completable-dag-async';
import { forkjoinWorkstealCurriculumBank, evaluateForkjoinWorkstealMastery, scoreForkjoinWorkstealRecursiveTaskCutSignal } from '../../curriculum/javaconcurrency/forkjoin-worksteal';
import { stampedLockOptimisticCurriculumBank, evaluateStampedLockOptimisticMastery, scoreStampedLockOptimisticTryOptimisticReadSignal } from '../../curriculum/javaconcurrency/stamped-lock-optimistic';

describe('SkillForge javaconcurrency curriculum modules', () => {
  it('evaluates VirtualThreadPinning mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of virtualThreadPinningCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateVirtualThreadPinningMastery(scores);
    expect(passed.totalNodes).toBe(virtualThreadPinningCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = virtualThreadPinningCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateVirtualThreadPinningMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreVirtualThreadPinningCarrierPoolPinSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates LockfreeCasAba mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of lockfreeCasAbaCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateLockfreeCasAbaMastery(scores);
    expect(passed.totalNodes).toBe(lockfreeCasAbaCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = lockfreeCasAbaCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateLockfreeCasAbaMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreLockfreeCasAbaAtomicStampedSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates CompletableDagAsync mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of completableDagAsyncCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateCompletableDagAsyncMastery(scores);
    expect(passed.totalNodes).toBe(completableDagAsyncCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = completableDagAsyncCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateCompletableDagAsyncMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreCompletableDagAsyncThenComposeFlatSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates ForkjoinWorksteal mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of forkjoinWorkstealCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateForkjoinWorkstealMastery(scores);
    expect(passed.totalNodes).toBe(forkjoinWorkstealCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = forkjoinWorkstealCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateForkjoinWorkstealMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreForkjoinWorkstealRecursiveTaskCutSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates StampedLockOptimistic mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of stampedLockOptimisticCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateStampedLockOptimisticMastery(scores);
    expect(passed.totalNodes).toBe(stampedLockOptimisticCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = stampedLockOptimisticCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateStampedLockOptimisticMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreStampedLockOptimisticTryOptimisticReadSignal(95, 100, 1)).toBeLessThan(95);
  });
});
