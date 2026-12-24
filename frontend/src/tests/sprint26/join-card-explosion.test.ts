import { checkJoinCardExplosion } from '../../modules/sprint26/join-card-explosion';

describe('checkJoinCardExplosion', () => {
  it('passes valid join_card_explosion_val readings within [1, 10000] rows', () => {
    const res = checkJoinCardExplosion({ targetId: 'sql-26-a', reading: 5000.5 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 10000 and validates bounds', () => {
    expect(checkJoinCardExplosion({ targetId: 'sql-26-b', reading: 12499.75 }).passed).toBe(false);
    expect(() => checkJoinCardExplosion({ targetId: '', reading: 5000.5 })).toThrow('targetId');
    expect(() => checkJoinCardExplosion({ targetId: 'sql-26-c', reading: -2 })).toThrow('join_card_explosion_val');
  });
});
