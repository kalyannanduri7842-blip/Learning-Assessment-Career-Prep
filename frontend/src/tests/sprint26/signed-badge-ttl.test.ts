import { checkSignedBadgeTtl } from '../../modules/sprint26/signed-badge-ttl';

describe('checkSignedBadgeTtl', () => {
  it('passes valid signed_badge_ttl_val readings within [0, 300] sec', () => {
    const res = checkSignedBadgeTtl({ targetId: 'security-26-a', reading: 150.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 300 and validates bounds', () => {
    expect(checkSignedBadgeTtl({ targetId: 'security-26-b', reading: 375.0 }).passed).toBe(false);
    expect(() => checkSignedBadgeTtl({ targetId: '', reading: 150.0 })).toThrow('targetId');
    expect(() => checkSignedBadgeTtl({ targetId: 'security-26-c', reading: -2 })).toThrow('signed_badge_ttl_val');
  });
});
