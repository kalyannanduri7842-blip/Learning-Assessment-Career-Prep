import { verifyCompileWallMs } from '../../modules/sprint100/compile-wall-ms';

describe('verifyCompileWallMs', () => {
  it('passes valid compile_wall_ms_val inside [50, 3500] ms', () => {
    const res = verifyCompileWallMs({ subjectId: 'sandbox-100-a', measured: 1775.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 3500 and invalid inputs', () => {
    expect(verifyCompileWallMs({ subjectId: 'sandbox-100-b', measured: 4362.5 }).passed).toBe(false);
    expect(() => verifyCompileWallMs({ subjectId: '', measured: 1775.0 })).toThrow('subjectId');
    expect(() => verifyCompileWallMs({ subjectId: 'sandbox-100-c', measured: -3 })).toThrow('compile_wall_ms_val');
  });
});
