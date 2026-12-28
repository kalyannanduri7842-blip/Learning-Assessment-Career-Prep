import { verifyStreakFreezeCap } from '../../modules/sprint100/streak-freeze-cap';

describe('verifyStreakFreezeCap', () => {
  it('passes valid streak_freeze_cap_val inside [0, 5] shields', () => {
    const res = verifyStreakFreezeCap({ subjectId: 'gamify-100-a', measured: 2.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 5 and invalid inputs', () => {
    expect(verifyStreakFreezeCap({ subjectId: 'gamify-100-b', measured: 9.0 }).passed).toBe(false);
    expect(() => verifyStreakFreezeCap({ subjectId: '', measured: 2.5 })).toThrow('subjectId');
    expect(() => verifyStreakFreezeCap({ subjectId: 'gamify-100-c', measured: -3 })).toThrow('streak_freeze_cap_val');
  });
});
