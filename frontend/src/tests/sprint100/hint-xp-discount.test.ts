import { verifyHintXpDiscount } from '../../modules/sprint100/hint-xp-discount';

describe('verifyHintXpDiscount', () => {
  it('passes valid hint_xp_discount_val inside [0, 50] pct_cut', () => {
    const res = verifyHintXpDiscount({ subjectId: 'gamify-100-a', measured: 25.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 50 and invalid inputs', () => {
    expect(verifyHintXpDiscount({ subjectId: 'gamify-100-b', measured: 62.5 }).passed).toBe(false);
    expect(() => verifyHintXpDiscount({ subjectId: '', measured: 25.0 })).toThrow('subjectId');
    expect(() => verifyHintXpDiscount({ subjectId: 'gamify-100-c', measured: -3 })).toThrow('hint_xp_discount_val');
  });
});
