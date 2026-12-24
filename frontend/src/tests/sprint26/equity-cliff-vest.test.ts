import { checkEquityCliffVest } from '../../modules/sprint26/equity-cliff-vest';

describe('checkEquityCliffVest', () => {
  it('passes valid equity_cliff_vest_val readings within [1, 48] months', () => {
    const res = checkEquityCliffVest({ targetId: 'career-26-a', reading: 24.5 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 48 and validates bounds', () => {
    expect(checkEquityCliffVest({ targetId: 'career-26-b', reading: 59.75 }).passed).toBe(false);
    expect(() => checkEquityCliffVest({ targetId: '', reading: 24.5 })).toThrow('targetId');
    expect(() => checkEquityCliffVest({ targetId: 'career-26-c', reading: -2 })).toThrow('equity_cliff_vest_val');
  });
});
