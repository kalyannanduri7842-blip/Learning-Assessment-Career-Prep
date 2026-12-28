import { verifyStdoutBytesCap } from '../../modules/sprint100/stdout-bytes-cap';

describe('verifyStdoutBytesCap', () => {
  it('passes valid stdout_bytes_cap_val inside [0, 65536] bytes', () => {
    const res = verifyStdoutBytesCap({ subjectId: 'sandbox-100-a', measured: 32768.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 65536 and invalid inputs', () => {
    expect(verifyStdoutBytesCap({ subjectId: 'sandbox-100-b', measured: 81920.0 }).passed).toBe(false);
    expect(() => verifyStdoutBytesCap({ subjectId: '', measured: 32768.0 })).toThrow('subjectId');
    expect(() => verifyStdoutBytesCap({ subjectId: 'sandbox-100-c', measured: -3 })).toThrow('stdout_bytes_cap_val');
  });
});
