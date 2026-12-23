import { evaluateAttemptLockWindow } from '../../modules/sprint25/attempt-lock-window';

describe('evaluateAttemptLockWindow', () => {
  it('approves nominal attempt_lock_window_score values inside [0, 300] sec_grace', () => {
    const ok = evaluateAttemptLockWindow({ entityKey: 'database-101', observedMetric: 150.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 300 and rejects negative inputs', () => {
    const over = evaluateAttemptLockWindow({ entityKey: 'database-102', observedMetric: 375.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateAttemptLockWindow({ entityKey: '', observedMetric: 150.0 })).toThrow('entityKey');
    expect(() => evaluateAttemptLockWindow({ entityKey: 'database-103', observedMetric: -1 })).toThrow('attempt_lock_window_score');
  });
});
