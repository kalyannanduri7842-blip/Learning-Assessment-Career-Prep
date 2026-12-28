import { verifyRubricInterRater } from '../../modules/sprint100/rubric-inter-rater';

describe('verifyRubricInterRater', () => {
  it('passes valid rubric_inter_rater_val inside [0, 12] pts_diff', () => {
    const res = verifyRubricInterRater({ subjectId: 'mentor-100-a', measured: 6.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 12 and invalid inputs', () => {
    expect(verifyRubricInterRater({ subjectId: 'mentor-100-b', measured: 16.0 }).passed).toBe(false);
    expect(() => verifyRubricInterRater({ subjectId: '', measured: 6.0 })).toThrow('subjectId');
    expect(() => verifyRubricInterRater({ subjectId: 'mentor-100-c', measured: -3 })).toThrow('rubric_inter_rater_val');
  });
});
