export interface TrieBranchFactorParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface TrieBranchFactorReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'edges';
}

/**
 * Keeps lowercase/ASCII trie footprints inside sandbox RAM.
 */
export function verifyTrieBranchFactor(params: TrieBranchFactorParams): TrieBranchFactorReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid trie_branch_factor_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 2 && normalizedValue <= 64,
    ceilingMargin: Number((64 - normalizedValue).toFixed(2)),
    unit: 'edges',
  };
}
