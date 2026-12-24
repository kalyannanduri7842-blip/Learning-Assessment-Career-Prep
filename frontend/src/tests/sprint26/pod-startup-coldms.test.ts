import { checkPodStartupColdms } from '../../modules/sprint26/pod-startup-coldms';

describe('checkPodStartupColdms', () => {
  it('passes valid pod_startup_coldms_val readings within [20, 1500] ms', () => {
    const res = checkPodStartupColdms({ targetId: 'cloud-26-a', reading: 760.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 1500 and validates bounds', () => {
    expect(checkPodStartupColdms({ targetId: 'cloud-26-b', reading: 1870.0 }).passed).toBe(false);
    expect(() => checkPodStartupColdms({ targetId: '', reading: 760.0 })).toThrow('targetId');
    expect(() => checkPodStartupColdms({ targetId: 'cloud-26-c', reading: -2 })).toThrow('pod_startup_coldms_val');
  });
});
