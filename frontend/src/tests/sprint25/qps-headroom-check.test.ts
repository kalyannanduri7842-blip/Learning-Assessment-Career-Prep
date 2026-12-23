import { evaluateQpsHeadroomCheck } from '../../modules/sprint25/qps-headroom-check';

describe('evaluateQpsHeadroomCheck', () => {
  it('approves nominal qps_headroom_check_score values inside [20, 85] pct_util', () => {
    const ok = evaluateQpsHeadroomCheck({ entityKey: 'sysdesign-101', observedMetric: 52.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 85 and rejects negative inputs', () => {
    const over = evaluateQpsHeadroomCheck({ entityKey: 'sysdesign-102', observedMetric: 101.25 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateQpsHeadroomCheck({ entityKey: '', observedMetric: 52.5 })).toThrow('entityKey');
    expect(() => evaluateQpsHeadroomCheck({ entityKey: 'sysdesign-103', observedMetric: -1 })).toThrow('qps_headroom_check_score');
  });
});
