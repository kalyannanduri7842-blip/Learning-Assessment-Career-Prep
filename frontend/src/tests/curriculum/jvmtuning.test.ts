import { zgcG1PauseProfileCurriculumBank, evaluateZgcG1PauseProfileMastery, scoreZgcG1PauseProfileHumongousRegionSignal } from '../../curriculum/jvmtuning/zgc-g1-pause-profile';
import { jitEscapeInliningCurriculumBank, evaluateJitEscapeInliningMastery, scoreJitEscapeInliningScalarReplacementSignal } from '../../curriculum/jvmtuning/jit-escape-inlining';
import { springProxyTxCurriculumBank, evaluateSpringProxyTxMastery, scoreSpringProxyTxSelfInvocationPitSignal } from '../../curriculum/jvmtuning/spring-proxy-tx';
import { nettyZeroCopyIoCurriculumBank, evaluateNettyZeroCopyIoMastery, scoreNettyZeroCopyIoEpollEventloopSignal } from '../../curriculum/jvmtuning/netty-zero-copy-io';
import { classloaderJfrProfileCurriculumBank, evaluateClassloaderJfrProfileMastery, scoreClassloaderJfrProfileFlamegraphCpuHotSignal } from '../../curriculum/jvmtuning/classloader-jit-jfr';

describe('SkillForge jvmtuning curriculum modules', () => {
  it('evaluates ZgcG1PauseProfile mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of zgcG1PauseProfileCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateZgcG1PauseProfileMastery(scores);
    expect(passed.totalNodes).toBe(zgcG1PauseProfileCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = zgcG1PauseProfileCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateZgcG1PauseProfileMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreZgcG1PauseProfileHumongousRegionSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates JitEscapeInlining mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of jitEscapeInliningCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateJitEscapeInliningMastery(scores);
    expect(passed.totalNodes).toBe(jitEscapeInliningCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = jitEscapeInliningCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateJitEscapeInliningMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreJitEscapeInliningScalarReplacementSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates SpringProxyTx mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of springProxyTxCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateSpringProxyTxMastery(scores);
    expect(passed.totalNodes).toBe(springProxyTxCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = springProxyTxCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateSpringProxyTxMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreSpringProxyTxSelfInvocationPitSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates NettyZeroCopyIo mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of nettyZeroCopyIoCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateNettyZeroCopyIoMastery(scores);
    expect(passed.totalNodes).toBe(nettyZeroCopyIoCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = nettyZeroCopyIoCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateNettyZeroCopyIoMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreNettyZeroCopyIoEpollEventloopSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates ClassloaderJfrProfile mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of classloaderJfrProfileCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateClassloaderJfrProfileMastery(scores);
    expect(passed.totalNodes).toBe(classloaderJfrProfileCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = classloaderJfrProfileCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateClassloaderJfrProfileMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreClassloaderJfrProfileFlamegraphCpuHotSignal(95, 100, 1)).toBeLessThan(95);
  });
});
