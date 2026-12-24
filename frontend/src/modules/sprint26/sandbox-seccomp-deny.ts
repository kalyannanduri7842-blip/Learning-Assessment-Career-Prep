export interface SandboxSeccompDenyRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface SandboxSeccompDenyVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'syscalls';
}

/**
 * Enforces strict zero banned-syscall violations in runners.
 */
export function checkSandboxSeccompDeny(req: SandboxSeccompDenyRequest): SandboxSeccompDenyVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid sandbox_seccomp_deny_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 0 && adjustedValue <= 0,
    remainingBuffer: Number((0 - adjustedValue).toFixed(2)),
    unit: 'syscalls',
  };
}
