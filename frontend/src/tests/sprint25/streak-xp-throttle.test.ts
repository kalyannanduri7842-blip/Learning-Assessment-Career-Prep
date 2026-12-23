import { evaluateStreakXpThrottle } from '../../modules/sprint25/streak-xp-throttle';

describe('evaluateStreakXpThrottle', () => {
  it('approves nominal streak_xp_throttle_score values inside [0, 1200] xp', () => {
    const ok = evaluateStreakXpThrottle({ entityKey: 'gamification-101', observedMetric: 600.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 1200 and rejects negative inputs', () => {
    const over = evaluateStreakXpThrottle({ entityKey: 'gamification-102', observedMetric: 1500.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateStreakXpThrottle({ entityKey: '', observedMetric: 600.0 })).toThrow('entityKey');
    expect(() => evaluateStreakXpThrottle({ entityKey: 'gamification-103', observedMetric: -1 })).toThrow('streak_xp_throttle_score');
  });
});
