import { verifyJwtSandboxTtlS } from '../../modules/sprint100/jwt-sandbox-ttl-s';

describe('verifyJwtSandboxTtlS', () => {
  it('passes valid jwt_sandbox_ttl_s_val inside [30, 900] seconds', () => {
    const res = verifyJwtSandboxTtlS({ subjectId: 'security-100-a', measured: 465.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 900 and invalid inputs', () => {
    expect(verifyJwtSandboxTtlS({ subjectId: 'security-100-b', measured: 1117.5 }).passed).toBe(false);
    expect(() => verifyJwtSandboxTtlS({ subjectId: '', measured: 465.0 })).toThrow('subjectId');
    expect(() => verifyJwtSandboxTtlS({ subjectId: 'security-100-c', measured: -3 })).toThrow('jwt_sandbox_ttl_s_val');
  });
});
