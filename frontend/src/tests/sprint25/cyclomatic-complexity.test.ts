import { evaluateCyclomaticComplexity } from '../../modules/sprint25/cyclomatic-complexity';

describe('evaluateCyclomaticComplexity', () => {
  it('approves nominal cyclomatic_complexity_score values inside [1, 12] branches', () => {
    const ok = evaluateCyclomaticComplexity({ entityKey: 'dsa-101', observedMetric: 6.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 12 and rejects negative inputs', () => {
    const over = evaluateCyclomaticComplexity({ entityKey: 'dsa-102', observedMetric: 17.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateCyclomaticComplexity({ entityKey: '', observedMetric: 6.5 })).toThrow('entityKey');
    expect(() => evaluateCyclomaticComplexity({ entityKey: 'dsa-103', observedMetric: -1 })).toThrow('cyclomatic_complexity_score');
  });
});
