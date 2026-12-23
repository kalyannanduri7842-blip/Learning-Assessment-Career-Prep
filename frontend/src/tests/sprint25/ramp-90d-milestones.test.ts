import { evaluateRamp90dMilestones } from '../../modules/sprint25/ramp-90d-milestones';

describe('evaluateRamp90dMilestones', () => {
  it('approves nominal ramp_90d_milestones_score values inside [70, 100] pct', () => {
    const ok = evaluateRamp90dMilestones({ entityKey: 'career-101', observedMetric: 85.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 100 and rejects negative inputs', () => {
    const over = evaluateRamp90dMilestones({ entityKey: 'career-102', observedMetric: 107.5 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateRamp90dMilestones({ entityKey: '', observedMetric: 85.0 })).toThrow('entityKey');
    expect(() => evaluateRamp90dMilestones({ entityKey: 'career-103', observedMetric: -1 })).toThrow('ramp_90d_milestones_score');
  });
});
