import { evaluateStudySprintLoad } from '../../modules/sprint25/study-sprint-load';

describe('evaluateStudySprintLoad', () => {
  it('approves nominal study_sprint_load_score values inside [4, 28] hours', () => {
    const ok = evaluateStudySprintLoad({ entityKey: 'analytics-101', observedMetric: 16.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 28 and rejects negative inputs', () => {
    const over = evaluateStudySprintLoad({ entityKey: 'analytics-102', observedMetric: 34.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateStudySprintLoad({ entityKey: '', observedMetric: 16.0 })).toThrow('entityKey');
    expect(() => evaluateStudySprintLoad({ entityKey: 'analytics-103', observedMetric: -1 })).toThrow('study_sprint_load_score');
  });
});
