export interface SpaceHeapBoundInput {
  readonly entityKey: string;
  readonly observedMetric: number;
  readonly modifierRate?: number;
}

export interface SpaceHeapBoundResult {
  readonly entityKey: string;
  readonly effectiveValue: number;
  readonly compliant: boolean;
  readonly headroom: number;
  readonly unit: 'MB';
}

/**
 * Enforces strict JVM/Node heap RSS memory budgets on live coding evaluations.
 */
export function evaluateSpaceHeapBound(input: SpaceHeapBoundInput): SpaceHeapBoundResult {
  if (!input.entityKey.trim()) {
    throw new Error('entityKey must not be blank');
  }
  const mod = input.modifierRate ?? 0;
  if (!Number.isFinite(input.observedMetric) || input.observedMetric < 0 || !Number.isFinite(mod) || mod < 0) {
    throw new Error('Invalid negative or non-finite space_heap_bound_score parameter');
  }
  const effectiveValue = Number((input.observedMetric * (1 + mod)).toFixed(2));
  const compliant = effectiveValue >= 8 && effectiveValue <= 256;
  return {
    entityKey: input.entityKey.trim(),
    effectiveValue,
    compliant,
    headroom: Number((256 - effectiveValue).toFixed(2)),
    unit: 'MB',
  };
}
