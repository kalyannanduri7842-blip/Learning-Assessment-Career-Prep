import { verifyBrowserExtCount } from '../../modules/sprint100/browser-ext-count';

describe('verifyBrowserExtCount', () => {
  it('passes valid browser_ext_count_val inside [0, 0] blocked_ext', () => {
    const res = verifyBrowserExtCount({ subjectId: 'proctor-100-a', measured: 0.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 0 and invalid inputs', () => {
    expect(verifyBrowserExtCount({ subjectId: 'proctor-100-b', measured: 4.0 }).passed).toBe(false);
    expect(() => verifyBrowserExtCount({ subjectId: '', measured: 0.0 })).toThrow('subjectId');
    expect(() => verifyBrowserExtCount({ subjectId: 'proctor-100-c', measured: -3 })).toThrow('browser_ext_count_val');
  });
});
