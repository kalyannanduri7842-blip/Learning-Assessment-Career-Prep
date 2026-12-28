import { verifyPipelineConvertPct } from '../../modules/sprint100/pipeline-convert-pct';

describe('verifyPipelineConvertPct', () => {
  it('passes valid pipeline_convert_pct_val inside [55, 100] pct', () => {
    const res = verifyPipelineConvertPct({ subjectId: 'career-100-a', measured: 77.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 100 and invalid inputs', () => {
    expect(verifyPipelineConvertPct({ subjectId: 'career-100-b', measured: 111.25 }).passed).toBe(false);
    expect(() => verifyPipelineConvertPct({ subjectId: '', measured: 77.5 })).toThrow('subjectId');
    expect(() => verifyPipelineConvertPct({ subjectId: 'career-100-c', measured: -3 })).toThrow('pipeline_convert_pct_val');
  });
});
