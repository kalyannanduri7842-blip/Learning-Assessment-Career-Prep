import { checkHintDecayPenalty } from '../../modules/sprint26/hint-decay-penalty';

describe('checkHintDecayPenalty', () => {
  it('passes valid hint_decay_penalty_val readings within [0, 3] hints_used', () => {
    const res = checkHintDecayPenalty({ targetId: 'adaptive-26-a', reading: 1.5 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 3 and validates bounds', () => {
    expect(checkHintDecayPenalty({ targetId: 'adaptive-26-b', reading: 7.0 }).passed).toBe(false);
    expect(() => checkHintDecayPenalty({ targetId: '', reading: 1.5 })).toThrow('targetId');
    expect(() => checkHintDecayPenalty({ targetId: 'adaptive-26-c', reading: -2 })).toThrow('hint_decay_penalty_val');
  });
});
