import { verifyRunnerWarmPoolPct } from '../../modules/sprint100/runner-warm-pool-pct';

describe('verifyRunnerWarmPoolPct', () => {
  it('passes valid runner_warm_pool_pct_val inside [85, 100] pct_warm', () => {
    const res = verifyRunnerWarmPoolPct({ subjectId: 'devops-100-a', measured: 92.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 100 and invalid inputs', () => {
    expect(verifyRunnerWarmPoolPct({ subjectId: 'devops-100-b', measured: 104.0 }).passed).toBe(false);
    expect(() => verifyRunnerWarmPoolPct({ subjectId: '', measured: 92.5 })).toThrow('subjectId');
    expect(() => verifyRunnerWarmPoolPct({ subjectId: 'devops-100-c', measured: -3 })).toThrow('runner_warm_pool_pct_val');
  });
});
