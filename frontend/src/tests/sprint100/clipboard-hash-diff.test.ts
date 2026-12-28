import { verifyClipboardHashDiff } from '../../modules/sprint100/clipboard-hash-diff';

describe('verifyClipboardHashDiff', () => {
  it('passes valid clipboard_hash_diff_val inside [0, 25] pct_paste', () => {
    const res = verifyClipboardHashDiff({ subjectId: 'proctor-100-a', measured: 12.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 25 and invalid inputs', () => {
    expect(verifyClipboardHashDiff({ subjectId: 'proctor-100-b', measured: 31.25 }).passed).toBe(false);
    expect(() => verifyClipboardHashDiff({ subjectId: '', measured: 12.5 })).toThrow('subjectId');
    expect(() => verifyClipboardHashDiff({ subjectId: 'proctor-100-c', measured: -3 })).toThrow('clipboard_hash_diff_val');
  });
});
