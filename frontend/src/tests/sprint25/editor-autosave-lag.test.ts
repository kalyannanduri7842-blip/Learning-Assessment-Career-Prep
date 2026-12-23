import { evaluateEditorAutosaveLag } from '../../modules/sprint25/editor-autosave-lag';

describe('evaluateEditorAutosaveLag', () => {
  it('approves nominal editor_autosave_lag_score values inside [0, 1500] ms', () => {
    const ok = evaluateEditorAutosaveLag({ entityKey: 'frontend-101', observedMetric: 750.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 1500 and rejects negative inputs', () => {
    const over = evaluateEditorAutosaveLag({ entityKey: 'frontend-102', observedMetric: 1875.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateEditorAutosaveLag({ entityKey: '', observedMetric: 750.0 })).toThrow('entityKey');
    expect(() => evaluateEditorAutosaveLag({ entityKey: 'frontend-103', observedMetric: -1 })).toThrow('editor_autosave_lag_score');
  });
});
