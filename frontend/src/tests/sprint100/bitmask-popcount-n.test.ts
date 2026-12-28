import { verifyBitmaskPopcountN } from '../../modules/sprint100/bitmask-popcount-n';

describe('verifyBitmaskPopcountN', () => {
  it('passes valid bitmask_popcount_n_val inside [1, 20] nodes', () => {
    const res = verifyBitmaskPopcountN({ subjectId: 'dsa-100-a', measured: 10.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 20 and invalid inputs', () => {
    expect(verifyBitmaskPopcountN({ subjectId: 'dsa-100-b', measured: 24.75 }).passed).toBe(false);
    expect(() => verifyBitmaskPopcountN({ subjectId: '', measured: 10.5 })).toThrow('subjectId');
    expect(() => verifyBitmaskPopcountN({ subjectId: 'dsa-100-c', measured: -3 })).toThrow('bitmask_popcount_n_val');
  });
});
