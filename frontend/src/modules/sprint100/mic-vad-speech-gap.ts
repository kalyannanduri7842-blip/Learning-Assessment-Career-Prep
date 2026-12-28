export interface MicVadSpeechGapParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface MicVadSpeechGapReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'alerts';
}

/**
 * Flags secondary voice activity bursts past threshold.
 */
export function verifyMicVadSpeechGap(params: MicVadSpeechGapParams): MicVadSpeechGapReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid mic_vad_speech_gap_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 0 && normalizedValue <= 10,
    ceilingMargin: Number((10 - normalizedValue).toFixed(2)),
    unit: 'alerts',
  };
}
