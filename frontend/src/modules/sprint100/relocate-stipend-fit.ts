export interface RelocateStipendFitParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface RelocateStipendFitReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'pct_cover';
}

/**
 * Evaluates offer cash liquidity relative to city Tier.
 */
export function verifyRelocateStipendFit(params: RelocateStipendFitParams): RelocateStipendFitReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid relocate_stipend_fit_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 70 && normalizedValue <= 200,
    ceilingMargin: Number((200 - normalizedValue).toFixed(2)),
    unit: 'pct_cover',
  };
}
