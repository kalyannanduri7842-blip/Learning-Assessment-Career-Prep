export interface MigrationLockWaitRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface MigrationLockWaitVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'ms';
}

/**
 * Prevents long table locks during production schema rollouts.
 */
export function checkMigrationLockWait(req: MigrationLockWaitRequest): MigrationLockWaitVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid migration_lock_wait_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 50 && adjustedValue <= 3000,
    remainingBuffer: Number((3000 - adjustedValue).toFixed(2)),
    unit: 'ms',
  };
}
