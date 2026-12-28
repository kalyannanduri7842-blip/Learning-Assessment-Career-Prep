import { verifyCteRecursionDepth } from '../../modules/sprint100/cte-recursion-depth';

describe('verifyCteRecursionDepth', () => {
  it('passes valid cte_recursion_depth_val inside [1, 200] hops', () => {
    const res = verifyCteRecursionDepth({ subjectId: 'sql-100-a', measured: 100.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 200 and invalid inputs', () => {
    expect(verifyCteRecursionDepth({ subjectId: 'sql-100-b', measured: 249.75 }).passed).toBe(false);
    expect(() => verifyCteRecursionDepth({ subjectId: '', measured: 100.5 })).toThrow('subjectId');
    expect(() => verifyCteRecursionDepth({ subjectId: 'sql-100-c', measured: -3 })).toThrow('cte_recursion_depth_val');
  });
});
