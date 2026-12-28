import { verifyP99ReadBudgetMs } from '../../modules/sprint100/p99-read-budget-ms';

describe('verifyP99ReadBudgetMs', () => {
  it('passes valid p99_read_budget_ms_val inside [5, 120] ms', () => {
    const res = verifyP99ReadBudgetMs({ subjectId: 'sysdesign-100-a', measured: 62.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 120 and invalid inputs', () => {
    expect(verifyP99ReadBudgetMs({ subjectId: 'sysdesign-100-b', measured: 148.75 }).passed).toBe(false);
    expect(() => verifyP99ReadBudgetMs({ subjectId: '', measured: 62.5 })).toThrow('subjectId');
    expect(() => verifyP99ReadBudgetMs({ subjectId: 'sysdesign-100-c', measured: -3 })).toThrow('p99_read_budget_ms_val');
  });
});
