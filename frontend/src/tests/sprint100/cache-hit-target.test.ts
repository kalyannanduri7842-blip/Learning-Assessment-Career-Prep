import { verifyCacheHitTarget } from '../../modules/sprint100/cache-hit-target';

describe('verifyCacheHitTarget', () => {
  it('passes valid cache_hit_target_val inside [88, 100] pct_hit', () => {
    const res = verifyCacheHitTarget({ subjectId: 'sysdesign-100-a', measured: 94.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 100 and invalid inputs', () => {
    expect(verifyCacheHitTarget({ subjectId: 'sysdesign-100-b', measured: 104.0 }).passed).toBe(false);
    expect(() => verifyCacheHitTarget({ subjectId: '', measured: 94.0 })).toThrow('subjectId');
    expect(() => verifyCacheHitTarget({ subjectId: 'sysdesign-100-c', measured: -3 })).toThrow('cache_hit_target_val');
  });
});
