import { verifyDualMonitorEdges } from '../../modules/sprint100/dual-monitor-edges';

describe('verifyDualMonitorEdges', () => {
  it('passes valid dual_monitor_edges_val inside [1, 1] displays', () => {
    const res = verifyDualMonitorEdges({ subjectId: 'proctor-100-a', measured: 1.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 1 and invalid inputs', () => {
    expect(verifyDualMonitorEdges({ subjectId: 'proctor-100-b', measured: 5.0 }).passed).toBe(false);
    expect(() => verifyDualMonitorEdges({ subjectId: '', measured: 1.0 })).toThrow('subjectId');
    expect(() => verifyDualMonitorEdges({ subjectId: 'proctor-100-c', measured: -3 })).toThrow('dual_monitor_edges_val');
  });
});
