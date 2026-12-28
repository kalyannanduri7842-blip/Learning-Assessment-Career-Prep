import { verifyFeedbackNpsBand } from '../../modules/sprint100/feedback-nps-band';

describe('verifyFeedbackNpsBand', () => {
  it('passes valid feedback_nps_band_val inside [75, 100] pct_up', () => {
    const res = verifyFeedbackNpsBand({ subjectId: 'analytics-100-a', measured: 87.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 100 and invalid inputs', () => {
    expect(verifyFeedbackNpsBand({ subjectId: 'analytics-100-b', measured: 106.25 }).passed).toBe(false);
    expect(() => verifyFeedbackNpsBand({ subjectId: '', measured: 87.5 })).toThrow('subjectId');
    expect(() => verifyFeedbackNpsBand({ subjectId: 'analytics-100-c', measured: -3 })).toThrow('feedback_nps_band_val');
  });
});
