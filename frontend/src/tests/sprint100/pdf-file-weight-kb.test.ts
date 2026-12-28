import { verifyPdfFileWeightKb } from '../../modules/sprint100/pdf-file-weight-kb';

describe('verifyPdfFileWeightKb', () => {
  it('passes valid pdf_file_weight_kb_val inside [15, 2048] KB', () => {
    const res = verifyPdfFileWeightKb({ subjectId: 'resume-100-a', measured: 1031.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 2048 and invalid inputs', () => {
    expect(verifyPdfFileWeightKb({ subjectId: 'resume-100-b', measured: 2556.25 }).passed).toBe(false);
    expect(() => verifyPdfFileWeightKb({ subjectId: '', measured: 1031.5 })).toThrow('subjectId');
    expect(() => verifyPdfFileWeightKb({ subjectId: 'resume-100-c', measured: -3 })).toThrow('pdf_file_weight_kb_val');
  });
});
