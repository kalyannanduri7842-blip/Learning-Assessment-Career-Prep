import { verifySm2EaseFactor } from '../../modules/sprint100/sm2-ease-factor';

describe('verifySm2EaseFactor', () => {
  it('passes valid sm2_ease_factor_val inside [1.3, 3.0] ease', () => {
    const res = verifySm2EaseFactor({ subjectId: 'adaptive-100-a', measured: 2.15 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 3.0 and invalid inputs', () => {
    expect(verifySm2EaseFactor({ subjectId: 'adaptive-100-b', measured: 7.0 }).passed).toBe(false);
    expect(() => verifySm2EaseFactor({ subjectId: '', measured: 2.15 })).toThrow('subjectId');
    expect(() => verifySm2EaseFactor({ subjectId: 'adaptive-100-c', measured: -3 })).toThrow('sm2_ease_factor_val');
  });
});
