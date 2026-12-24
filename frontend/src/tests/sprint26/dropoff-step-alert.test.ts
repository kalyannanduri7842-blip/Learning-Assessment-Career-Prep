import { checkDropoffStepAlert } from '../../modules/sprint26/dropoff-step-alert';

describe('checkDropoffStepAlert', () => {
  it('passes valid dropoff_step_alert_val readings within [65, 100] pct_comp', () => {
    const res = checkDropoffStepAlert({ targetId: 'analytics-26-a', reading: 82.5 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 100 and validates bounds', () => {
    expect(checkDropoffStepAlert({ targetId: 'analytics-26-b', reading: 108.75 }).passed).toBe(false);
    expect(() => checkDropoffStepAlert({ targetId: '', reading: 82.5 })).toThrow('targetId');
    expect(() => checkDropoffStepAlert({ targetId: 'analytics-26-c', reading: -2 })).toThrow('dropoff_step_alert_val');
  });
});
