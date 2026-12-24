import { checkReferralMatchFit } from '../../modules/sprint26/referral-match-fit';

describe('checkReferralMatchFit', () => {
  it('passes valid referral_match_fit_val readings within [70, 100] pct_fit', () => {
    const res = checkReferralMatchFit({ targetId: 'career-26-a', reading: 85.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 100 and validates bounds', () => {
    expect(checkReferralMatchFit({ targetId: 'career-26-b', reading: 107.5 }).passed).toBe(false);
    expect(() => checkReferralMatchFit({ targetId: '', reading: 85.0 })).toThrow('targetId');
    expect(() => checkReferralMatchFit({ targetId: 'career-26-c', reading: -2 })).toThrow('referral_match_fit_val');
  });
});
