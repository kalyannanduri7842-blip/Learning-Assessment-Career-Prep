export interface CanaryErrorCeilingRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface CanaryErrorCeilingVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'pct_5xx';
}

/**
 * Aborts canary rollout cleanly if 5xx ratio climbs >1.5%.
 */
export function checkCanaryErrorCeiling(req: CanaryErrorCeilingRequest): CanaryErrorCeilingVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid canary_error_ceiling_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 0 && adjustedValue <= 1.5,
    remainingBuffer: Number((1.5 - adjustedValue).toFixed(2)),
    unit: 'pct_5xx',
  };
}
