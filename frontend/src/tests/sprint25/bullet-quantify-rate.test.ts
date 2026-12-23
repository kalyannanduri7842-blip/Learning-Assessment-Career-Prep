import { evaluateBulletQuantifyRate } from '../../modules/sprint25/bullet-quantify-rate';

describe('evaluateBulletQuantifyRate', () => {
  it('approves nominal bullet_quantify_rate_score values inside [55, 100] pct', () => {
    const ok = evaluateBulletQuantifyRate({ entityKey: 'resume-101', observedMetric: 77.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 100 and rejects negative inputs', () => {
    const over = evaluateBulletQuantifyRate({ entityKey: 'resume-102', observedMetric: 111.25 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateBulletQuantifyRate({ entityKey: '', observedMetric: 77.5 })).toThrow('entityKey');
    expect(() => evaluateBulletQuantifyRate({ entityKey: 'resume-103', observedMetric: -1 })).toThrow('bullet_quantify_rate_score');
  });
});
