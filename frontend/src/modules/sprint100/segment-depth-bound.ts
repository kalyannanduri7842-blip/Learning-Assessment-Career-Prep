export interface SegmentDepthBoundParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface SegmentDepthBoundReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'levels';
}

/**
 * Caps balanced tree depth against 4xN bounds.
 */
export function verifySegmentDepthBound(params: SegmentDepthBoundParams): SegmentDepthBoundReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid segment_depth_bound_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 1 && normalizedValue <= 24,
    ceilingMargin: Number((24 - normalizedValue).toFixed(2)),
    unit: 'levels',
  };
}
