import { checkMentorCsatFloor } from '../../modules/sprint26/mentor-csat-floor';

describe('checkMentorCsatFloor', () => {
  it('passes valid mentor_csat_floor_val readings within [84, 100] pct_csat', () => {
    const res = checkMentorCsatFloor({ targetId: 'analytics-26-a', reading: 92.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 100 and validates bounds', () => {
    expect(checkMentorCsatFloor({ targetId: 'analytics-26-b', reading: 104.0 }).passed).toBe(false);
    expect(() => checkMentorCsatFloor({ targetId: '', reading: 92.0 })).toThrow('targetId');
    expect(() => checkMentorCsatFloor({ targetId: 'analytics-26-c', reading: -2 })).toThrow('mentor_csat_floor_val');
  });
});
