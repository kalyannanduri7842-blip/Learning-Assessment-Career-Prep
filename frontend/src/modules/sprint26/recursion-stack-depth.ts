export interface RecursionStackDepthRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface RecursionStackDepthVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'frames';
}

/**
 * Prevents stack overflow crashes in candidate recursive tree evaluations.
 */
export function checkRecursionStackDepth(req: RecursionStackDepthRequest): RecursionStackDepthVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid recursion_stack_depth_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 1 && adjustedValue <= 1024,
    remainingBuffer: Number((1024 - adjustedValue).toFixed(2)),
    unit: 'frames',
  };
}
