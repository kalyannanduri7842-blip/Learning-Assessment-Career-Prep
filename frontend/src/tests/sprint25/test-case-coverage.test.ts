import { evaluateTestCaseCoverage } from '../../modules/sprint25/test-case-coverage';

describe('evaluateTestCaseCoverage', () => {
  it('approves nominal test_case_coverage_score values inside [80, 100] pct', () => {
    const ok = evaluateTestCaseCoverage({ entityKey: 'sandbox-101', observedMetric: 90.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 100 and rejects negative inputs', () => {
    const over = evaluateTestCaseCoverage({ entityKey: 'sandbox-102', observedMetric: 105.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateTestCaseCoverage({ entityKey: '', observedMetric: 90.0 })).toThrow('entityKey');
    expect(() => evaluateTestCaseCoverage({ entityKey: 'sandbox-103', observedMetric: -1 })).toThrow('test_case_coverage_score');
  });
});
