import { evaluateBadgeExamFloor } from '../../modules/sprint25/badge-exam-floor';

describe('evaluateBadgeExamFloor', () => {
  it('approves nominal badge_exam_floor_score values inside [80, 100] score', () => {
    const ok = evaluateBadgeExamFloor({ entityKey: 'certs-101', observedMetric: 90.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 100 and rejects negative inputs', () => {
    const over = evaluateBadgeExamFloor({ entityKey: 'certs-102', observedMetric: 105.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateBadgeExamFloor({ entityKey: '', observedMetric: 90.0 })).toThrow('entityKey');
    expect(() => evaluateBadgeExamFloor({ entityKey: 'certs-103', observedMetric: -1 })).toThrow('badge_exam_floor_score');
  });
});
