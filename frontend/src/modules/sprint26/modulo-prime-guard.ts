export interface ModuloPrimeGuardRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface ModuloPrimeGuardVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'mod';
}

/**
 * Validates intermediate 64-bit safe modulo test assertions.
 */
export function checkModuloPrimeGuard(req: ModuloPrimeGuardRequest): ModuloPrimeGuardVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid modulo_prime_guard_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 1 && adjustedValue <= 1000000007,
    remainingBuffer: Number((1000000007 - adjustedValue).toFixed(2)),
    unit: 'mod',
  };
}
