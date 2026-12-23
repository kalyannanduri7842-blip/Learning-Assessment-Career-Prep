import { evaluateReviewSlaHours } from '../../modules/sprint25/review-sla-hours';

describe('evaluateReviewSlaHours', () => {
  it('approves nominal review_sla_hours_score values inside [1, 24] hours', () => {
    const ok = evaluateReviewSlaHours({ entityKey: 'mentor-101', observedMetric: 12.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 24 and rejects negative inputs', () => {
    const over = evaluateReviewSlaHours({ entityKey: 'mentor-102', observedMetric: 29.75 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateReviewSlaHours({ entityKey: '', observedMetric: 12.5 })).toThrow('entityKey');
    expect(() => evaluateReviewSlaHours({ entityKey: 'mentor-103', observedMetric: -1 })).toThrow('review_sla_hours_score');
  });
});
