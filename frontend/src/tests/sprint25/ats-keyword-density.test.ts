import { evaluateAtsKeywordDensity } from '../../modules/sprint25/ats-keyword-density';

describe('evaluateAtsKeywordDensity', () => {
  it('approves nominal ats_keyword_density_score values inside [40, 88] pct', () => {
    const ok = evaluateAtsKeywordDensity({ entityKey: 'resume-101', observedMetric: 64.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 88 and rejects negative inputs', () => {
    const over = evaluateAtsKeywordDensity({ entityKey: 'resume-102', observedMetric: 100.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateAtsKeywordDensity({ entityKey: '', observedMetric: 64.0 })).toThrow('entityKey');
    expect(() => evaluateAtsKeywordDensity({ entityKey: 'resume-103', observedMetric: -1 })).toThrow('ats_keyword_density_score');
  });
});
