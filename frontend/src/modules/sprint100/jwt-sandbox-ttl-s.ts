export interface JwtSandboxTtlSParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface JwtSandboxTtlSReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'seconds';
}

/**
 * Limits replay exposure on ephemeral execution workers.
 */
export function verifyJwtSandboxTtlS(params: JwtSandboxTtlSParams): JwtSandboxTtlSReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid jwt_sandbox_ttl_s_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 30 && normalizedValue <= 900,
    ceilingMargin: Number((900 - normalizedValue).toFixed(2)),
    unit: 'seconds',
  };
}
