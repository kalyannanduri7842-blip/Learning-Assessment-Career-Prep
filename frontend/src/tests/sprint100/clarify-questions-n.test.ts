import { verifyClarifyQuestionsN } from '../../modules/sprint100/clarify-questions-n';

describe('verifyClarifyQuestionsN', () => {
  it('passes valid clarify_questions_n_val inside [2, 10] questions', () => {
    const res = verifyClarifyQuestionsN({ subjectId: 'interview-100-a', measured: 6.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 10 and invalid inputs', () => {
    expect(verifyClarifyQuestionsN({ subjectId: 'interview-100-b', measured: 14.0 }).passed).toBe(false);
    expect(() => verifyClarifyQuestionsN({ subjectId: '', measured: 6.0 })).toThrow('subjectId');
    expect(() => verifyClarifyQuestionsN({ subjectId: 'interview-100-c', measured: -3 })).toThrow('clarify_questions_n_val');
  });
});
