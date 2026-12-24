export interface WebcamGazeDriftRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface WebcamGazeDriftVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'sec_drift';
}

/**
 * Monitors sustained off-screen gaze windows during finals.
 */
export function checkWebcamGazeDrift(req: WebcamGazeDriftRequest): WebcamGazeDriftVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid webcam_gaze_drift_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 0 && adjustedValue <= 12,
    remainingBuffer: Number((12 - adjustedValue).toFixed(2)),
    unit: 'sec_drift',
  };
}
