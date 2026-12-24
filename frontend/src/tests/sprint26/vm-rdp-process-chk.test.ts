import { checkVmRdpProcessChk } from '../../modules/sprint26/vm-rdp-process-chk';

describe('checkVmRdpProcessChk', () => {
  it('passes valid vm_rdp_process_chk_val readings within [0, 0] blocked_procs', () => {
    const res = checkVmRdpProcessChk({ targetId: 'proctor-26-a', reading: 0.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 0 and validates bounds', () => {
    expect(checkVmRdpProcessChk({ targetId: 'proctor-26-b', reading: 4.0 }).passed).toBe(false);
    expect(() => checkVmRdpProcessChk({ targetId: '', reading: 0.0 })).toThrow('targetId');
    expect(() => checkVmRdpProcessChk({ targetId: 'proctor-26-c', reading: -2 })).toThrow('vm_rdp_process_chk_val');
  });
});
