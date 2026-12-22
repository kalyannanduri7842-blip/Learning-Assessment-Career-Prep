import { dijkstraHeapRelaxCurriculumBank, evaluateDijkstraHeapRelaxMastery, scoreDijkstraHeapRelaxMinHeapEdgeSignal } from '../../curriculum/graphalgorithms/dijkstra-heap-relax';
import { bellmanFordCycleCurriculumBank, evaluateBellmanFordCycleMastery, scoreBellmanFordCycleNegativeCycleSignal } from '../../curriculum/graphalgorithms/bellman-ford-cycle';
import { kahnTopologicalDagCurriculumBank, evaluateKahnTopologicalDagMastery, scoreKahnTopologicalDagIndegreeZeroSignal } from '../../curriculum/graphalgorithms/kahn-topological-dag';
import { tarjanSccBridgesCurriculumBank, evaluateTarjanSccBridgesMastery, scoreTarjanSccBridgesLowlinkDfsSignal } from '../../curriculum/graphalgorithms/tarjan-scc-bridges';
import { kruskalDsuForestCurriculumBank, evaluateKruskalDsuForestMastery, scoreKruskalDsuForestPathCompressionSignal } from '../../curriculum/graphalgorithms/kruskal-dsu-forest';

describe('SkillForge graphalgorithms curriculum modules', () => {
  it('evaluates DijkstraHeapRelax mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of dijkstraHeapRelaxCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateDijkstraHeapRelaxMastery(scores);
    expect(passed.totalNodes).toBe(dijkstraHeapRelaxCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = dijkstraHeapRelaxCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateDijkstraHeapRelaxMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreDijkstraHeapRelaxMinHeapEdgeSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates BellmanFordCycle mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of bellmanFordCycleCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateBellmanFordCycleMastery(scores);
    expect(passed.totalNodes).toBe(bellmanFordCycleCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = bellmanFordCycleCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateBellmanFordCycleMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreBellmanFordCycleNegativeCycleSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates KahnTopologicalDag mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of kahnTopologicalDagCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateKahnTopologicalDagMastery(scores);
    expect(passed.totalNodes).toBe(kahnTopologicalDagCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = kahnTopologicalDagCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateKahnTopologicalDagMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreKahnTopologicalDagIndegreeZeroSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates TarjanSccBridges mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of tarjanSccBridgesCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateTarjanSccBridgesMastery(scores);
    expect(passed.totalNodes).toBe(tarjanSccBridgesCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = tarjanSccBridgesCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateTarjanSccBridgesMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreTarjanSccBridgesLowlinkDfsSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates KruskalDsuForest mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of kruskalDsuForestCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateKruskalDsuForestMastery(scores);
    expect(passed.totalNodes).toBe(kruskalDsuForestCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = kruskalDsuForestCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateKruskalDsuForestMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreKruskalDsuForestPathCompressionSignal(95, 100, 1)).toBeLessThan(95);
  });
});
