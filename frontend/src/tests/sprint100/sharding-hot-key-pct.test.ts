import { verifyShardingHotKeyPct } from '../../modules/sprint100/sharding-hot-key-pct';

describe('verifyShardingHotKeyPct', () => {
  it('passes valid sharding_hot_key_pct_val inside [0, 15] pct_skew', () => {
    const res = verifyShardingHotKeyPct({ subjectId: 'sysdesign-100-a', measured: 7.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 15 and invalid inputs', () => {
    expect(verifyShardingHotKeyPct({ subjectId: 'sysdesign-100-b', measured: 19.0 }).passed).toBe(false);
    expect(() => verifyShardingHotKeyPct({ subjectId: '', measured: 7.5 })).toThrow('subjectId');
    expect(() => verifyShardingHotKeyPct({ subjectId: 'sysdesign-100-c', measured: -3 })).toThrow('sharding_hot_key_pct_val');
  });
});
