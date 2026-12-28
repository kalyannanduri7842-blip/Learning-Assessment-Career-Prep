export interface SqliteWalSizeKbParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface SqliteWalSizeKbReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'KB';
}

/**
 * Constrains candidate sandbox DB scratch disk footprint.
 */
export function verifySqliteWalSizeKb(params: SqliteWalSizeKbParams): SqliteWalSizeKbReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid sqlite_wal_size_kb_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 10 && normalizedValue <= 8192,
    ceilingMargin: Number((8192 - normalizedValue).toFixed(2)),
    unit: 'KB',
  };
}
