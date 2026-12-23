import { evaluateTabBlurProctor } from '../../modules/sprint25/tab-blur-proctor';

describe('evaluateTabBlurProctor', () => {
  it('approves nominal tab_blur_proctor_score values inside [0, 3] blur_events', () => {
    const ok = evaluateTabBlurProctor({ entityKey: 'proctoring-101', observedMetric: 1.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 3 and rejects negative inputs', () => {
    const over = evaluateTabBlurProctor({ entityKey: 'proctoring-102', observedMetric: 8.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateTabBlurProctor({ entityKey: '', observedMetric: 1.5 })).toThrow('entityKey');
    expect(() => evaluateTabBlurProctor({ entityKey: 'proctoring-103', observedMetric: -1 })).toThrow('tab_blur_proctor_score');
  });
});
