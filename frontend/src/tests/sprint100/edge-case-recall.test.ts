import { verifyEdgeCaseRecall } from '../../modules/sprint100/edge-case-recall';

describe('verifyEdgeCaseRecall', () => {
  it('passes valid edge_case_recall_val inside [70, 100] pct_cases', () => {
    const res = verifyEdgeCaseRecall({ subjectId: 'interview-100-a', measured: 85.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 100 and invalid inputs', () => {
    expect(verifyEdgeCaseRecall({ subjectId: 'interview-100-b', measured: 107.5 }).passed).toBe(false);
    expect(() => verifyEdgeCaseRecall({ subjectId: '', measured: 85.0 })).toThrow('subjectId');
    expect(() => verifyEdgeCaseRecall({ subjectId: 'interview-100-c', measured: -3 })).toThrow('edge_case_recall_val');
  });
});
