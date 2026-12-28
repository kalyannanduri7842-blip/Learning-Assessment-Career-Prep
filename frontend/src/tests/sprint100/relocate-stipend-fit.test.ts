import { verifyRelocateStipendFit } from '../../modules/sprint100/relocate-stipend-fit';

describe('verifyRelocateStipendFit', () => {
  it('passes valid relocate_stipend_fit_val inside [70, 200] pct_cover', () => {
    const res = verifyRelocateStipendFit({ subjectId: 'career-100-a', measured: 135.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 200 and invalid inputs', () => {
    expect(verifyRelocateStipendFit({ subjectId: 'career-100-b', measured: 232.5 }).passed).toBe(false);
    expect(() => verifyRelocateStipendFit({ subjectId: '', measured: 135.0 })).toThrow('subjectId');
    expect(() => verifyRelocateStipendFit({ subjectId: 'career-100-c', measured: -3 })).toThrow('relocate_stipend_fit_val');
  });
});
