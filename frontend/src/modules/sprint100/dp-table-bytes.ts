export interface DpTableBytesParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface DpTableBytesReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'MB';
}

/**
 * Prevents OOM in 2D bottom-up candidate DP runs.
 */
export function verifyDpTableBytes(params: DpTableBytesParams): DpTableBytesReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid dp_table_bytes_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 1 && normalizedValue <= 128,
    ceilingMargin: Number((128 - normalizedValue).toFixed(2)),
    unit: 'MB',
  };
}
