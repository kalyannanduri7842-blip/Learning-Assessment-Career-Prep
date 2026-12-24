import { checkGraphEdgeDensity } from '../../modules/sprint26/graph-edge-density';

describe('checkGraphEdgeDensity', () => {
  it('passes valid graph_edge_density_val readings within [10, 50000] edges', () => {
    const res = checkGraphEdgeDensity({ targetId: 'dsa-26-a', reading: 25005.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 50000 and validates bounds', () => {
    expect(checkGraphEdgeDensity({ targetId: 'dsa-26-b', reading: 62497.5 }).passed).toBe(false);
    expect(() => checkGraphEdgeDensity({ targetId: '', reading: 25005.0 })).toThrow('targetId');
    expect(() => checkGraphEdgeDensity({ targetId: 'dsa-26-c', reading: -2 })).toThrow('graph_edge_density_val');
  });
});
