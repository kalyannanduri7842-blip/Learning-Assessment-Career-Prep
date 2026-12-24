import { checkModuloPrimeGuard } from '../../modules/sprint26/modulo-prime-guard';

describe('checkModuloPrimeGuard', () => {
  it('passes valid modulo_prime_guard_val readings within [1, 1000000007] mod', () => {
    const res = checkModuloPrimeGuard({ targetId: 'dsa-26-a', reading: 500000004.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 1000000007 and validates bounds', () => {
    expect(checkModuloPrimeGuard({ targetId: 'dsa-26-b', reading: 1250000008.5 }).passed).toBe(false);
    expect(() => checkModuloPrimeGuard({ targetId: '', reading: 500000004.0 })).toThrow('targetId');
    expect(() => checkModuloPrimeGuard({ targetId: 'dsa-26-c', reading: -2 })).toThrow('modulo_prime_guard_val');
  });
});
