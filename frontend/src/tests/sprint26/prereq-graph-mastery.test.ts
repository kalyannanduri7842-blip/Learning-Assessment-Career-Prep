import { checkPrereqGraphMastery } from '../../modules/sprint26/prereq-graph-mastery';

describe('checkPrereqGraphMastery', () => {
  it('passes valid prereq_graph_mastery_val readings within [78, 100] pct', () => {
    const res = checkPrereqGraphMastery({ targetId: 'adaptive-26-a', reading: 89.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 100 and validates bounds', () => {
    expect(checkPrereqGraphMastery({ targetId: 'adaptive-26-b', reading: 105.5 }).passed).toBe(false);
    expect(() => checkPrereqGraphMastery({ targetId: '', reading: 89.0 })).toThrow('targetId');
    expect(() => checkPrereqGraphMastery({ targetId: 'adaptive-26-c', reading: -2 })).toThrow('prereq_graph_mastery_val');
  });
});
