export interface CodeCommentRatioRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface CodeCommentRatioVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'pct_notes';
}

/**
 * Balances concise helper explanations in live coding rounds.
 */
export function checkCodeCommentRatio(req: CodeCommentRatioRequest): CodeCommentRatioVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid code_comment_ratio_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 10 && adjustedValue <= 40,
    remainingBuffer: Number((40 - adjustedValue).toFixed(2)),
    unit: 'pct_notes',
  };
}
