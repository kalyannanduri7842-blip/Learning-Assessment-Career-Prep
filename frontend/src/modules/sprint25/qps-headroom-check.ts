export interface QpsHeadroomCheckInput {
  readonly entityKey: string;
  readonly observedMetric: number;
  readonly modifierRate?: number;
}

export interface QpsHeadroomCheckResult {
  readonly entityKey: string;
  readonly effectiveValue: number;
  readonly compliant: boolean;
  readonly headroom: number;
  readonly unit: 'pct_util';
}

/**
 * Validates proposed server fleet against 3x traffic burst bounds.
 */
export function evaluateQpsHeadroomCheck(input: QpsHeadroomCheckInput): QpsHeadroomCheckResult {
  if (!input.entityKey.trim()) {
    throw new Error('entityKey must not be blank');
  }
  const mod = input.modifierRate ?? 0;
  if (!Number.isFinite(input.observedMetric) || input.observedMetric < 0 || !Number.isFinite(mod) || mod < 0) {
    throw new Error('Invalid negative or non-finite qps_headroom_check_score parameter');
  }
  const effectiveValue = Number((input.observedMetric * (1 + mod)).toFixed(2));
  const compliant = effectiveValue >= 20 && effectiveValue <= 85;
  return {
    entityKey: input.entityKey.trim(),
    effectiveValue,
    compliant,
    headroom: Number((85 - effectiveValue).toFixed(2)),
    unit: 'pct_util',
  };
}
