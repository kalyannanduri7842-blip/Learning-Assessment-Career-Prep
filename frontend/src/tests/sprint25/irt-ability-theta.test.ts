import { evaluateIrtAbilityTheta } from '../../modules/sprint25/irt-ability-theta';

describe('evaluateIrtAbilityTheta', () => {
  it('approves nominal irt_ability_theta_score values inside [1, 95] theta_idx', () => {
    const ok = evaluateIrtAbilityTheta({ entityKey: 'adaptive-101', observedMetric: 48.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 95 and rejects negative inputs', () => {
    const over = evaluateIrtAbilityTheta({ entityKey: 'adaptive-102', observedMetric: 118.5 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateIrtAbilityTheta({ entityKey: '', observedMetric: 48.0 })).toThrow('entityKey');
    expect(() => evaluateIrtAbilityTheta({ entityKey: 'adaptive-103', observedMetric: -1 })).toThrow('irt_ability_theta_score');
  });
});
