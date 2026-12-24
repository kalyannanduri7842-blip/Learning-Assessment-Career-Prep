import { checkContestTiebreakMs } from '../../modules/sprint26/contest-tiebreak-ms';

describe('checkContestTiebreakMs', () => {
  it('passes valid contest_tiebreak_ms_val readings within [0, 300] penalty_min', () => {
    const res = checkContestTiebreakMs({ targetId: 'gamify-26-a', reading: 150.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 300 and validates bounds', () => {
    expect(checkContestTiebreakMs({ targetId: 'gamify-26-b', reading: 375.0 }).passed).toBe(false);
    expect(() => checkContestTiebreakMs({ targetId: '', reading: 150.0 })).toThrow('targetId');
    expect(() => checkContestTiebreakMs({ targetId: 'gamify-26-c', reading: -2 })).toThrow('contest_tiebreak_ms_val');
  });
});
