import { verifyFenwickUpdateOps } from '../../modules/sprint100/fenwick-update-ops';

describe('verifyFenwickUpdateOps', () => {
  it('passes valid fenwick_update_ops_val inside [5, 400] ms', () => {
    const res = verifyFenwickUpdateOps({ subjectId: 'dsa-100-a', measured: 202.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 400 and invalid inputs', () => {
    expect(verifyFenwickUpdateOps({ subjectId: 'dsa-100-b', measured: 498.75 }).passed).toBe(false);
    expect(() => verifyFenwickUpdateOps({ subjectId: '', measured: 202.5 })).toThrow('subjectId');
    expect(() => verifyFenwickUpdateOps({ subjectId: 'dsa-100-c', measured: -3 })).toThrow('fenwick_update_ops_val');
  });
});
