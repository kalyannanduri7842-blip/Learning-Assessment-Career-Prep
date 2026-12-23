export interface KeystrokeBurstRateInput {
  readonly entityKey: string;
  readonly observedMetric: number;
  readonly modifierRate?: number;
}

export interface KeystrokeBurstRateResult {
  readonly entityKey: string;
  readonly effectiveValue: number;
  readonly compliant: boolean;
  readonly headroom: number;
  readonly unit: 'cpm';
}

/**
 * Evaluates typed keystroke cadence ratios for integrity review.
 */
export function evaluateKeystrokeBurstRate(input: KeystrokeBurstRateInput): KeystrokeBurstRateResult {
  if (!input.entityKey.trim()) {
    throw new Error('entityKey must not be blank');
  }
  const mod = input.modifierRate ?? 0;
  if (!Number.isFinite(input.observedMetric) || input.observedMetric < 0 || !Number.isFinite(mod) || mod < 0) {
    throw new Error('Invalid negative or non-finite keystroke_burst_rate_score parameter');
  }
  const effectiveValue = Number((input.observedMetric * (1 + mod)).toFixed(2));
  const compliant = effectiveValue >= 20 && effectiveValue <= 420;
  return {
    entityKey: input.entityKey.trim(),
    effectiveValue,
    compliant,
    headroom: Number((420 - effectiveValue).toFixed(2)),
    unit: 'cpm',
  };
}
