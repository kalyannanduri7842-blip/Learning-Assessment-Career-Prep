export interface ColdTopicDecayParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface ColdTopicDecayReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'pct_decay';
}

/**
 * Surfaces decaying DP/SQL skills for refresh drills.
 */
export function verifyColdTopicDecay(params: ColdTopicDecayParams): ColdTopicDecayReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid cold_topic_decay_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 0 && normalizedValue <= 20,
    ceilingMargin: Number((20 - normalizedValue).toFixed(2)),
    unit: 'pct_decay',
  };
}
