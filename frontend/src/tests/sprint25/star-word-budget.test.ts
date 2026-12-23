import { evaluateStarWordBudget } from '../../modules/sprint25/star-word-budget';

describe('evaluateStarWordBudget', () => {
  it('approves nominal star_word_budget_score values inside [45, 180] seconds', () => {
    const ok = evaluateStarWordBudget({ entityKey: 'interview-101', observedMetric: 112.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 180 and rejects negative inputs', () => {
    const over = evaluateStarWordBudget({ entityKey: 'interview-102', observedMetric: 213.75 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateStarWordBudget({ entityKey: '', observedMetric: 112.5 })).toThrow('entityKey');
    expect(() => evaluateStarWordBudget({ entityKey: 'interview-103', observedMetric: -1 })).toThrow('star_word_budget_score');
  });
});
