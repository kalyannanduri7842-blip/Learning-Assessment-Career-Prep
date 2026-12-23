import { evaluateCodingTimeLimit } from '../../modules/sprint25/coding-time-limit';

describe('evaluateCodingTimeLimit', () => {
  it('approves nominal coding_time_limit_score values inside [10, 2000] ms', () => {
    const ok = evaluateCodingTimeLimit({ entityKey: 'dsa-101', observedMetric: 1005.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 2000 and rejects negative inputs', () => {
    const over = evaluateCodingTimeLimit({ entityKey: 'dsa-102', observedMetric: 2497.5 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateCodingTimeLimit({ entityKey: '', observedMetric: 1005.0 })).toThrow('entityKey');
    expect(() => evaluateCodingTimeLimit({ entityKey: 'dsa-103', observedMetric: -1 })).toThrow('coding_time_limit_score');
  });
});
