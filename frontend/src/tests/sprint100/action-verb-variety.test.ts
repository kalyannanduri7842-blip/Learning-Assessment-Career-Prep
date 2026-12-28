import { verifyActionVerbVariety } from '../../modules/sprint100/action-verb-variety';

describe('verifyActionVerbVariety', () => {
  it('passes valid action_verb_variety_val inside [6, 40] unique_verbs', () => {
    const res = verifyActionVerbVariety({ subjectId: 'resume-100-a', measured: 23.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 40 and invalid inputs', () => {
    expect(verifyActionVerbVariety({ subjectId: 'resume-100-b', measured: 48.5 }).passed).toBe(false);
    expect(() => verifyActionVerbVariety({ subjectId: '', measured: 23.0 })).toThrow('subjectId');
    expect(() => verifyActionVerbVariety({ subjectId: 'resume-100-c', measured: -3 })).toThrow('action_verb_variety_val');
  });
});
