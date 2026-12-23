export interface EditorAutosaveLagInput {
  readonly entityKey: string;
  readonly observedMetric: number;
  readonly modifierRate?: number;
}

export interface EditorAutosaveLagResult {
  readonly entityKey: string;
  readonly effectiveValue: number;
  readonly compliant: boolean;
  readonly headroom: number;
  readonly unit: 'ms';
}

/**
 * Monitors local draft snapshot lag during IDE sessions.
 */
export function evaluateEditorAutosaveLag(input: EditorAutosaveLagInput): EditorAutosaveLagResult {
  if (!input.entityKey.trim()) {
    throw new Error('entityKey must not be blank');
  }
  const mod = input.modifierRate ?? 0;
  if (!Number.isFinite(input.observedMetric) || input.observedMetric < 0 || !Number.isFinite(mod) || mod < 0) {
    throw new Error('Invalid negative or non-finite editor_autosave_lag_score parameter');
  }
  const effectiveValue = Number((input.observedMetric * (1 + mod)).toFixed(2));
  const compliant = effectiveValue >= 0 && effectiveValue <= 1500;
  return {
    entityKey: input.entityKey.trim(),
    effectiveValue,
    compliant,
    headroom: Number((1500 - effectiveValue).toFixed(2)),
    unit: 'ms',
  };
}
