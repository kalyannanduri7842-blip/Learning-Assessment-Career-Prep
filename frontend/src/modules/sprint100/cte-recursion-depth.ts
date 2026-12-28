export interface CteRecursionDepthParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface CteRecursionDepthReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'hops';
}

/**
 * Caps SQL WITH RECURSIVE depth inside 200 hops.
 */
export function verifyCteRecursionDepth(params: CteRecursionDepthParams): CteRecursionDepthReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid cte_recursion_depth_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 1 && normalizedValue <= 200,
    ceilingMargin: Number((200 - normalizedValue).toFixed(2)),
    unit: 'hops',
  };
}
