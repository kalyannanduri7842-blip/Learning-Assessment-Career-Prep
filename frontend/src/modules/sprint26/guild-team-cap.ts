export interface GuildTeamCapRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface GuildTeamCapVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'members';
}

/**
 * Bounds study cohorts to high-accountability small groups.
 */
export function checkGuildTeamCap(req: GuildTeamCapRequest): GuildTeamCapVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid guild_team_cap_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 3 && adjustedValue <= 12,
    remainingBuffer: Number((12 - adjustedValue).toFixed(2)),
    unit: 'members',
  };
}
