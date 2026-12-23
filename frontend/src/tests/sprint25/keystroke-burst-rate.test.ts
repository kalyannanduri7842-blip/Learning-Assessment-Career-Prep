import { evaluateKeystrokeBurstRate } from '../../modules/sprint25/keystroke-burst-rate';

describe('evaluateKeystrokeBurstRate', () => {
  it('approves nominal keystroke_burst_rate_score values inside [20, 420] cpm', () => {
    const ok = evaluateKeystrokeBurstRate({ entityKey: 'proctoring-101', observedMetric: 220.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 420 and rejects negative inputs', () => {
    const over = evaluateKeystrokeBurstRate({ entityKey: 'proctoring-102', observedMetric: 520.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateKeystrokeBurstRate({ entityKey: '', observedMetric: 220.0 })).toThrow('entityKey');
    expect(() => evaluateKeystrokeBurstRate({ entityKey: 'proctoring-103', observedMetric: -1 })).toThrow('keystroke_burst_rate_score');
  });
});
