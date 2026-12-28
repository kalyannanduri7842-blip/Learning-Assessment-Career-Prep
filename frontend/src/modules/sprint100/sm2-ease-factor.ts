export interface Sm2EaseFactorParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface Sm2EaseFactorReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'ease';
}

/**
 * Prevents premature card retirement in FSRS/SM-2 decks.
 */
export function verifySm2EaseFactor(params: Sm2EaseFactorParams): Sm2EaseFactorReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid sm2_ease_factor_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 1.3 && normalizedValue <= 3.0,
    ceilingMargin: Number((3.0 - normalizedValue).toFixed(2)),
    unit: 'ease',
  };
}
