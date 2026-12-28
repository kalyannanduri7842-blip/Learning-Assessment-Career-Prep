export interface CompileWallMsParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface CompileWallMsReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'ms';
}

/**
 * Monitors warm runner compiler cache responsiveness.
 */
export function verifyCompileWallMs(params: CompileWallMsParams): CompileWallMsReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid compile_wall_ms_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 50 && normalizedValue <= 3500,
    ceilingMargin: Number((3500 - normalizedValue).toFixed(2)),
    unit: 'ms',
  };
}
