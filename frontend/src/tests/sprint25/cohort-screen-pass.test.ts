import { evaluateCohortScreenPass } from '../../modules/sprint25/cohort-screen-pass';

describe('evaluateCohortScreenPass', () => {
  it('approves nominal cohort_screen_pass_score values inside [70, 100] pct', () => {
    const ok = evaluateCohortScreenPass({ entityKey: 'analytics-101', observedMetric: 85.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 100 and rejects negative inputs', () => {
    const over = evaluateCohortScreenPass({ entityKey: 'analytics-102', observedMetric: 107.5 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateCohortScreenPass({ entityKey: '', observedMetric: 85.0 })).toThrow('entityKey');
    expect(() => evaluateCohortScreenPass({ entityKey: 'analytics-103', observedMetric: -1 })).toThrow('cohort_screen_pass_score');
  });
});
