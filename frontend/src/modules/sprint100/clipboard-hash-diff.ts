export interface ClipboardHashDiffParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface ClipboardHashDiffReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'pct_paste';
}

/**
 * Detects sudden un-typed code injections during finals.
 */
export function verifyClipboardHashDiff(params: ClipboardHashDiffParams): ClipboardHashDiffReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid clipboard_hash_diff_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 0 && normalizedValue <= 25,
    ceilingMargin: Number((25 - normalizedValue).toFixed(2)),
    unit: 'pct_paste',
  };
}
