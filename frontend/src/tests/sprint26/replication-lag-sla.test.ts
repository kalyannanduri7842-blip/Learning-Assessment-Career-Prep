import { checkReplicationLagSla } from '../../modules/sprint26/replication-lag-sla';

describe('checkReplicationLagSla', () => {
  it('passes valid replication_lag_sla_val readings within [5, 250] ms_lag', () => {
    const res = checkReplicationLagSla({ targetId: 'sysdesign-26-a', reading: 127.5 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 250 and validates bounds', () => {
    expect(checkReplicationLagSla({ targetId: 'sysdesign-26-b', reading: 311.25 }).passed).toBe(false);
    expect(() => checkReplicationLagSla({ targetId: '', reading: 127.5 })).toThrow('targetId');
    expect(() => checkReplicationLagSla({ targetId: 'sysdesign-26-c', reading: -2 })).toThrow('replication_lag_sla_val');
  });
});
