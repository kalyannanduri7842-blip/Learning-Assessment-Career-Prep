import { checkCodeCommentRatio } from '../../modules/sprint26/code-comment-ratio';

describe('checkCodeCommentRatio', () => {
  it('passes valid code_comment_ratio_val readings within [10, 40] pct_notes', () => {
    const res = checkCodeCommentRatio({ targetId: 'interview-26-a', reading: 25.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 40 and validates bounds', () => {
    expect(checkCodeCommentRatio({ targetId: 'interview-26-b', reading: 47.5 }).passed).toBe(false);
    expect(() => checkCodeCommentRatio({ targetId: '', reading: 25.0 })).toThrow('targetId');
    expect(() => checkCodeCommentRatio({ targetId: 'interview-26-c', reading: -2 })).toThrow('code_comment_ratio_val');
  });
});
