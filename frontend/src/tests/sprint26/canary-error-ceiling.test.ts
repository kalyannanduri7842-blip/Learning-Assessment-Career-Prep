import { checkCanaryErrorCeiling } from '../../modules/sprint26/canary-error-ceiling';

describe('checkCanaryErrorCeiling', () => {
  it('passes valid canary_error_ceiling_val readings within [0, 1.5] pct_5xx', () => {
    const res = checkCanaryErrorCeiling({ targetId: 'devops-26-a', reading: 0.75 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 1.5 and validates bounds', () => {
    expect(checkCanaryErrorCeiling({ targetId: 'devops-26-b', reading: 5.5 }).passed).toBe(false);
    expect(() => checkCanaryErrorCeiling({ targetId: '', reading: 0.75 })).toThrow('targetId');
    expect(() => checkCanaryErrorCeiling({ targetId: 'devops-26-c', reading: -2 })).toThrow('canary_error_ceiling_val');
  });
});
