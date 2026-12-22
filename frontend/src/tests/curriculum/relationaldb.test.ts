import { btreePageSelectivityCurriculumBank, evaluateBtreePageSelectivityMastery, scoreBtreePageSelectivityCompositeLeftmostSignal } from '../../curriculum/relationaldb/btree-page-selectivity';
import { mvccIsolationAnomalyCurriculumBank, evaluateMvccIsolationAnomalyMastery, scoreMvccIsolationAnomalyDirtyReadGuardSignal } from '../../curriculum/relationaldb/mvcc-isolation-anomaly';
import { joinPlannerHashCurriculumBank, evaluateJoinPlannerHashMastery, scoreJoinPlannerHashHashJoinSpillSignal } from '../../curriculum/relationaldb/join-planner-hash';
import { windowCteAnalyticsCurriculumBank, evaluateWindowCteAnalyticsMastery, scoreWindowCteAnalyticsDenseRankFrameSignal } from '../../curriculum/relationaldb/window-cte-analytics';
import { shardedPostgresKeyCurriculumBank, evaluateShardedPostgresKeyMastery, scoreShardedPostgresKeyTenantColocationSignal } from '../../curriculum/relationaldb/sharded-postgres-key';

describe('SkillForge relationaldb curriculum modules', () => {
  it('evaluates BtreePageSelectivity mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of btreePageSelectivityCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateBtreePageSelectivityMastery(scores);
    expect(passed.totalNodes).toBe(btreePageSelectivityCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = btreePageSelectivityCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateBtreePageSelectivityMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreBtreePageSelectivityCompositeLeftmostSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates MvccIsolationAnomaly mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of mvccIsolationAnomalyCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateMvccIsolationAnomalyMastery(scores);
    expect(passed.totalNodes).toBe(mvccIsolationAnomalyCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = mvccIsolationAnomalyCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateMvccIsolationAnomalyMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreMvccIsolationAnomalyDirtyReadGuardSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates JoinPlannerHash mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of joinPlannerHashCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateJoinPlannerHashMastery(scores);
    expect(passed.totalNodes).toBe(joinPlannerHashCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = joinPlannerHashCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateJoinPlannerHashMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreJoinPlannerHashHashJoinSpillSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates WindowCteAnalytics mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of windowCteAnalyticsCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateWindowCteAnalyticsMastery(scores);
    expect(passed.totalNodes).toBe(windowCteAnalyticsCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = windowCteAnalyticsCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateWindowCteAnalyticsMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreWindowCteAnalyticsDenseRankFrameSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates ShardedPostgresKey mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of shardedPostgresKeyCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateShardedPostgresKeyMastery(scores);
    expect(passed.totalNodes).toBe(shardedPostgresKeyCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = shardedPostgresKeyCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateShardedPostgresKeyMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreShardedPostgresKeyTenantColocationSignal(95, 100, 1)).toBeLessThan(95);
  });
});
