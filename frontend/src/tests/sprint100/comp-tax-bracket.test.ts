import { verifyCompTaxBracket } from '../../modules/sprint100/comp-tax-bracket';

describe('verifyCompTaxBracket', () => {
  it('passes valid comp_tax_bracket_val inside [0, 50] pct_tax', () => {
    const res = verifyCompTaxBracket({ subjectId: 'career-100-a', measured: 25.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 50 and invalid inputs', () => {
    expect(verifyCompTaxBracket({ subjectId: 'career-100-b', measured: 62.5 }).passed).toBe(false);
    expect(() => verifyCompTaxBracket({ subjectId: '', measured: 25.0 })).toThrow('subjectId');
    expect(() => verifyCompTaxBracket({ subjectId: 'career-100-c', measured: -3 })).toThrow('comp_tax_bracket_val');
  });
});
