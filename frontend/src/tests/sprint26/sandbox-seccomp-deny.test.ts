import { checkSandboxSeccompDeny } from '../../modules/sprint26/sandbox-seccomp-deny';

describe('checkSandboxSeccompDeny', () => {
  it('passes valid sandbox_seccomp_deny_val readings within [0, 0] syscalls', () => {
    const res = checkSandboxSeccompDeny({ targetId: 'security-26-a', reading: 0.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 0 and validates bounds', () => {
    expect(checkSandboxSeccompDeny({ targetId: 'security-26-b', reading: 4.0 }).passed).toBe(false);
    expect(() => checkSandboxSeccompDeny({ targetId: '', reading: 0.0 })).toThrow('targetId');
    expect(() => checkSandboxSeccompDeny({ targetId: 'security-26-c', reading: -2 })).toThrow('sandbox_seccomp_deny_val');
  });
});
