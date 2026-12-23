import { evaluateQueryScanCost } from '../../modules/sprint25/query-scan-cost';

describe('evaluateQueryScanCost', () => {
  it('approves nominal query_scan_cost_score values inside [1, 1500] cost_units', () => {
    const ok = evaluateQueryScanCost({ entityKey: 'sql-101', observedMetric: 750.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 1500 and rejects negative inputs', () => {
    const over = evaluateQueryScanCost({ entityKey: 'sql-102', observedMetric: 1874.75 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateQueryScanCost({ entityKey: '', observedMetric: 750.5 })).toThrow('entityKey');
    expect(() => evaluateQueryScanCost({ entityKey: 'sql-103', observedMetric: -1 })).toThrow('query_scan_cost_score');
  });
});
