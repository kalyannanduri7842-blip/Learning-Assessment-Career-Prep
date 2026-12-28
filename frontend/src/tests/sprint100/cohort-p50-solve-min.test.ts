import { verifyCohortP50SolveMin } from '../../modules/sprint100/cohort-p50-solve-min';

describe('verifyCohortP50SolveMin', () => {
  it('passes valid cohort_p50_solve_min_val inside [8, 45] minutes', () => {
    const res = verifyCohortP50SolveMin({ subjectId: 'analytics-100-a', measured: 26.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 45 and invalid inputs', () => {
    expect(verifyCohortP50SolveMin({ subjectId: 'analytics-100-b', measured: 54.25 }).passed).toBe(false);
    expect(() => verifyCohortP50SolveMin({ subjectId: '', measured: 26.5 })).toThrow('subjectId');
    expect(() => verifyCohortP50SolveMin({ subjectId: 'analytics-100-c', measured: -3 })).toThrow('cohort_p50_solve_min_val');
  });
});
