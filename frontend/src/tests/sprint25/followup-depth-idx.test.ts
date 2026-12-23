import { evaluateFollowupDepthIdx } from '../../modules/sprint25/followup-depth-idx';

describe('evaluateFollowupDepthIdx', () => {
  it('approves nominal followup_depth_idx_score values inside [60, 100] points', () => {
    const ok = evaluateFollowupDepthIdx({ entityKey: 'interview-101', observedMetric: 80.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 100 and rejects negative inputs', () => {
    const over = evaluateFollowupDepthIdx({ entityKey: 'interview-102', observedMetric: 110.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateFollowupDepthIdx({ entityKey: '', observedMetric: 80.0 })).toThrow('entityKey');
    expect(() => evaluateFollowupDepthIdx({ entityKey: 'interview-103', observedMetric: -1 })).toThrow('followup_depth_idx_score');
  });
});
