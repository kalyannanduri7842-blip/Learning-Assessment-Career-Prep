import { consistentHashRingCurriculumBank, evaluateConsistentHashRingMastery, scoreConsistentHashRingVirtualNodesSignal } from '../../curriculum/distributedcache/consistent-hash-ring';
import { cacheStampedeGuardCurriculumBank, evaluateCacheStampedeGuardMastery, scoreCacheStampedeGuardSingleflightMuxSignal } from '../../curriculum/distributedcache/cache-stampede-guard';
import { evictionTinylfuLruCurriculumBank, evaluateEvictionTinylfuLruMastery, scoreEvictionTinylfuLruWindowLruSignal } from '../../curriculum/distributedcache/eviction-tinylfu-lru';
import { raftQuorumConsensusCurriculumBank, evaluateRaftQuorumConsensusMastery, scoreRaftQuorumConsensusLeaderLeaseSignal } from '../../curriculum/distributedcache/raft-quorum-consensus';
import { crdtVectorClockCurriculumBank, evaluateCrdtVectorClockMastery, scoreCrdtVectorClockLamportOrderSignal } from '../../curriculum/distributedcache/crdt-vector-clock';

describe('SkillForge distributedcache curriculum modules', () => {
  it('evaluates ConsistentHashRing mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of consistentHashRingCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateConsistentHashRingMastery(scores);
    expect(passed.totalNodes).toBe(consistentHashRingCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = consistentHashRingCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateConsistentHashRingMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreConsistentHashRingVirtualNodesSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates CacheStampedeGuard mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of cacheStampedeGuardCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateCacheStampedeGuardMastery(scores);
    expect(passed.totalNodes).toBe(cacheStampedeGuardCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = cacheStampedeGuardCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateCacheStampedeGuardMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreCacheStampedeGuardSingleflightMuxSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates EvictionTinylfuLru mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of evictionTinylfuLruCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateEvictionTinylfuLruMastery(scores);
    expect(passed.totalNodes).toBe(evictionTinylfuLruCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = evictionTinylfuLruCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateEvictionTinylfuLruMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreEvictionTinylfuLruWindowLruSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates RaftQuorumConsensus mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of raftQuorumConsensusCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateRaftQuorumConsensusMastery(scores);
    expect(passed.totalNodes).toBe(raftQuorumConsensusCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = raftQuorumConsensusCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateRaftQuorumConsensusMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreRaftQuorumConsensusLeaderLeaseSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates CrdtVectorClock mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of crdtVectorClockCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateCrdtVectorClockMastery(scores);
    expect(passed.totalNodes).toBe(crdtVectorClockCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = crdtVectorClockCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateCrdtVectorClockMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreCrdtVectorClockLamportOrderSignal(95, 100, 1)).toBeLessThan(95);
  });
});
