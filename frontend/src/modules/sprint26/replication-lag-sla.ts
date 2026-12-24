export interface ReplicationLagSlaRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface ReplicationLagSlaVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'ms_lag';
}

/**
 * Evaluates read-after-write consistency trade-off budgets.
 */
export function checkReplicationLagSla(req: ReplicationLagSlaRequest): ReplicationLagSlaVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid replication_lag_sla_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 5 && adjustedValue <= 250,
    remainingBuffer: Number((250 - adjustedValue).toFixed(2)),
    unit: 'ms_lag',
  };
}
