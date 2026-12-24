import { checkGuildTeamCap } from '../../modules/sprint26/guild-team-cap';

describe('checkGuildTeamCap', () => {
  it('passes valid guild_team_cap_val readings within [3, 12] members', () => {
    const res = checkGuildTeamCap({ targetId: 'gamify-26-a', reading: 7.5 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 12 and validates bounds', () => {
    expect(checkGuildTeamCap({ targetId: 'gamify-26-b', reading: 16.0 }).passed).toBe(false);
    expect(() => checkGuildTeamCap({ targetId: '', reading: 7.5 })).toThrow('targetId');
    expect(() => checkGuildTeamCap({ targetId: 'gamify-26-c', reading: -2 })).toThrow('guild_team_cap_val');
  });
});
