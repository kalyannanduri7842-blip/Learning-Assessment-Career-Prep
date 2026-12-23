import { evaluateFsrsRetentionTarget } from '../../modules/sprint25/fsrs-retention-target';

describe('evaluateFsrsRetentionTarget', () => {
  it('approves nominal fsrs_retention_target_score values inside [75, 98] pct', () => {
    const ok = evaluateFsrsRetentionTarget({ entityKey: 'adaptive-101', observedMetric: 86.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 98 and rejects negative inputs', () => {
    const over = evaluateFsrsRetentionTarget({ entityKey: 'adaptive-102', observedMetric: 103.75 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateFsrsRetentionTarget({ entityKey: '', observedMetric: 86.5 })).toThrow('entityKey');
    expect(() => evaluateFsrsRetentionTarget({ entityKey: 'adaptive-103', observedMetric: -1 })).toThrow('fsrs_retention_target_score');
  });
});
