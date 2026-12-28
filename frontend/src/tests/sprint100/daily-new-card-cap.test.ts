import { verifyDailyNewCardCap } from '../../modules/sprint100/daily-new-card-cap';

describe('verifyDailyNewCardCap', () => {
  it('passes valid daily_new_card_cap_val inside [5, 30] cards_day', () => {
    const res = verifyDailyNewCardCap({ subjectId: 'adaptive-100-a', measured: 17.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 30 and invalid inputs', () => {
    expect(verifyDailyNewCardCap({ subjectId: 'adaptive-100-b', measured: 36.25 }).passed).toBe(false);
    expect(() => verifyDailyNewCardCap({ subjectId: '', measured: 17.5 })).toThrow('subjectId');
    expect(() => verifyDailyNewCardCap({ subjectId: 'adaptive-100-c', measured: -3 })).toThrow('daily_new_card_cap_val');
  });
});
