import { verifySegmentDepthBound } from '../../modules/sprint100/segment-depth-bound';

describe('verifySegmentDepthBound', () => {
  it('passes valid segment_depth_bound_val inside [1, 24] levels', () => {
    const res = verifySegmentDepthBound({ subjectId: 'dsa-100-a', measured: 12.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 24 and invalid inputs', () => {
    expect(verifySegmentDepthBound({ subjectId: 'dsa-100-b', measured: 29.75 }).passed).toBe(false);
    expect(() => verifySegmentDepthBound({ subjectId: '', measured: 12.5 })).toThrow('subjectId');
    expect(() => verifySegmentDepthBound({ subjectId: 'dsa-100-c', measured: -3 })).toThrow('segment_depth_bound_val');
  });
});
