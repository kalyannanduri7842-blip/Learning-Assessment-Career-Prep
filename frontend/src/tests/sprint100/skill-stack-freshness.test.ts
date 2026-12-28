import { verifySkillStackFreshness } from '../../modules/sprint100/skill-stack-freshness';

describe('verifySkillStackFreshness', () => {
  it('passes valid skill_stack_freshness_val inside [70, 100] pct_modern', () => {
    const res = verifySkillStackFreshness({ subjectId: 'resume-100-a', measured: 85.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 100 and invalid inputs', () => {
    expect(verifySkillStackFreshness({ subjectId: 'resume-100-b', measured: 107.5 }).passed).toBe(false);
    expect(() => verifySkillStackFreshness({ subjectId: '', measured: 85.0 })).toThrow('subjectId');
    expect(() => verifySkillStackFreshness({ subjectId: 'resume-100-c', measured: -3 })).toThrow('skill_stack_freshness_val');
  });
});
