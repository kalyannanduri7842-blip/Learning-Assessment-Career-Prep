export interface JoinCardExplosionRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface JoinCardExplosionVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'rows';
}

/**
 * Caps lab sandbox query result rows before UI pagination.
 */
export function checkJoinCardExplosion(req: JoinCardExplosionRequest): JoinCardExplosionVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid join_card_explosion_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 1 && adjustedValue <= 10000,
    remainingBuffer: Number((10000 - adjustedValue).toFixed(2)),
    unit: 'rows',
  };
}
