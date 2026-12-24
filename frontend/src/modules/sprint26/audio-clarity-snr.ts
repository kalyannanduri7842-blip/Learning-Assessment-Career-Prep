export interface AudioClaritySnrRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface AudioClaritySnrVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'db_snr';
}

/**
 * Warns speakers when background noise degrades clarity.
 */
export function checkAudioClaritySnr(req: AudioClaritySnrRequest): AudioClaritySnrVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid audio_clarity_snr_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 15 && adjustedValue <= 60,
    remainingBuffer: Number((60 - adjustedValue).toFixed(2)),
    unit: 'db_snr',
  };
}
