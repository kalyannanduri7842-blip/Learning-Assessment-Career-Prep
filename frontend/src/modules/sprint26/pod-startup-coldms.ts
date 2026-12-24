export interface PodStartupColdmsRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface PodStartupColdmsVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'ms';
}

/**
 * Monitors Kubernetes runner pod warm-pool spinup latency.
 */
export function checkPodStartupColdms(req: PodStartupColdmsRequest): PodStartupColdmsVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid pod_startup_coldms_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 20 && adjustedValue <= 1500,
    remainingBuffer: Number((1500 - adjustedValue).toFixed(2)),
    unit: 'ms',
  };
}
