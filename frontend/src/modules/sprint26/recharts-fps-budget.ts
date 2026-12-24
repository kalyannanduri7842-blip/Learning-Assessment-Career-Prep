export interface RechartsFpsBudgetRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface RechartsFpsBudgetVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'fps';
}

/**
 * Keeps interactive Recharts dashboard transitions smooth.
 */
export function checkRechartsFpsBudget(req: RechartsFpsBudgetRequest): RechartsFpsBudgetVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid recharts_fps_budget_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 30 && adjustedValue <= 120,
    remainingBuffer: Number((120 - adjustedValue).toFixed(2)),
    unit: 'fps',
  };
}
