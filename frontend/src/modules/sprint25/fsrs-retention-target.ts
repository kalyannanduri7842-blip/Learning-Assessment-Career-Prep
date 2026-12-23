export interface FsrsRetentionTargetInput {
  readonly entityKey: string;
  readonly observedMetric: number;
  readonly modifierRate?: number;
}

export interface FsrsRetentionTargetResult {
  readonly entityKey: string;
  readonly effectiveValue: number;
  readonly compliant: boolean;
  readonly headroom: number;
  readonly unit: 'pct';
}

/**
 * Tracks FSRS retention probability across DSA topic queues.
 */
export function evaluateFsrsRetentionTarget(input: FsrsRetentionTargetInput): FsrsRetentionTargetResult {
  if (!input.entityKey.trim()) {
    throw new Error('entityKey must not be blank');
  }
  const mod = input.modifierRate ?? 0;
  if (!Number.isFinite(input.observedMetric) || input.observedMetric < 0 || !Number.isFinite(mod) || mod < 0) {
    throw new Error('Invalid negative or non-finite fsrs_retention_target_score parameter');
  }
  const effectiveValue = Number((input.observedMetric * (1 + mod)).toFixed(2));
  const compliant = effectiveValue >= 75 && effectiveValue <= 98;
  return {
    entityKey: input.entityKey.trim(),
    effectiveValue,
    compliant,
    headroom: Number((98 - effectiveValue).toFixed(2)),
    unit: 'pct',
  };
}
