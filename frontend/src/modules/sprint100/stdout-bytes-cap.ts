export interface StdoutBytesCapParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface StdoutBytesCapReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'bytes';
}

/**
 * Prevents runaway println bombs crashing browser UI.
 */
export function verifyStdoutBytesCap(params: StdoutBytesCapParams): StdoutBytesCapReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid stdout_bytes_cap_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 0 && normalizedValue <= 65536,
    ceilingMargin: Number((65536 - normalizedValue).toFixed(2)),
    unit: 'bytes',
  };
}
