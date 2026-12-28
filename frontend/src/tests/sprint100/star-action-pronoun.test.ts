import { verifyStarActionPronoun } from '../../modules/sprint100/star-action-pronoun';

describe('verifyStarActionPronoun', () => {
  it('passes valid star_action_pronoun_val inside [60, 100] pct_own', () => {
    const res = verifyStarActionPronoun({ subjectId: 'interview-100-a', measured: 80.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 100 and invalid inputs', () => {
    expect(verifyStarActionPronoun({ subjectId: 'interview-100-b', measured: 110.0 }).passed).toBe(false);
    expect(() => verifyStarActionPronoun({ subjectId: '', measured: 80.0 })).toThrow('subjectId');
    expect(() => verifyStarActionPronoun({ subjectId: 'interview-100-c', measured: -3 })).toThrow('star_action_pronoun_val');
  });
});
