export interface ActionVerbVarietyParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface ActionVerbVarietyReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'unique_verbs';
}

/**
 * Prevents repetitive phrasing across experience entries.
 */
export function verifyActionVerbVariety(params: ActionVerbVarietyParams): ActionVerbVarietyReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid action_verb_variety_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 6 && normalizedValue <= 40,
    ceilingMargin: Number((40 - normalizedValue).toFixed(2)),
    unit: 'unique_verbs',
  };
}
