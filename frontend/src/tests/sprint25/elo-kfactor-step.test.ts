import { evaluateEloKfactorStep } from '../../modules/sprint25/elo-kfactor-step';

describe('evaluateEloKfactorStep', () => {
  it('approves nominal elo_kfactor_step_score values inside [1, 64] elo_delta', () => {
    const ok = evaluateEloKfactorStep({ entityKey: 'gamification-101', observedMetric: 32.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 64 and rejects negative inputs', () => {
    const over = evaluateEloKfactorStep({ entityKey: 'gamification-102', observedMetric: 79.75 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateEloKfactorStep({ entityKey: '', observedMetric: 32.5 })).toThrow('entityKey');
    expect(() => evaluateEloKfactorStep({ entityKey: 'gamification-103', observedMetric: -1 })).toThrow('elo_kfactor_step_score');
  });
});
