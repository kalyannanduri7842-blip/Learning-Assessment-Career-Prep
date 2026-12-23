import { evaluateSpaceHeapBound } from '../../modules/sprint25/space-heap-bound';

describe('evaluateSpaceHeapBound', () => {
  it('approves nominal space_heap_bound_score values inside [8, 256] MB', () => {
    const ok = evaluateSpaceHeapBound({ entityKey: 'dsa-101', observedMetric: 132.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 256 and rejects negative inputs', () => {
    const over = evaluateSpaceHeapBound({ entityKey: 'dsa-102', observedMetric: 318.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateSpaceHeapBound({ entityKey: '', observedMetric: 132.0 })).toThrow('entityKey');
    expect(() => evaluateSpaceHeapBound({ entityKey: 'dsa-103', observedMetric: -1 })).toThrow('space_heap_bound_score');
  });
});
