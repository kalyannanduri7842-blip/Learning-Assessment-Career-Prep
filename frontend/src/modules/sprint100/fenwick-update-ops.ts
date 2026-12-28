export interface FenwickUpdateOpsParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface FenwickUpdateOpsReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'ms';
}

/**
 * Benchmarks 100k Fenwick range queries inside 400ms.
 */
export function verifyFenwickUpdateOps(params: FenwickUpdateOpsParams): FenwickUpdateOpsReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid fenwick_update_ops_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 5 && normalizedValue <= 400,
    ceilingMargin: Number((400 - normalizedValue).toFixed(2)),
    unit: 'ms',
  };
}
