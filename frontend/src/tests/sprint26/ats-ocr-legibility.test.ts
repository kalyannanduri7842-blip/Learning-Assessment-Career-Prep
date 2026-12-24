import { checkAtsOcrLegibility } from '../../modules/sprint26/ats-ocr-legibility';

describe('checkAtsOcrLegibility', () => {
  it('passes valid ats_ocr_legibility_val readings within [85, 100] pct_conf', () => {
    const res = checkAtsOcrLegibility({ targetId: 'resume-26-a', reading: 92.5 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 100 and validates bounds', () => {
    expect(checkAtsOcrLegibility({ targetId: 'resume-26-b', reading: 104.0 }).passed).toBe(false);
    expect(() => checkAtsOcrLegibility({ targetId: '', reading: 92.5 })).toThrow('targetId');
    expect(() => checkAtsOcrLegibility({ targetId: 'resume-26-c', reading: -2 })).toThrow('ats_ocr_legibility_val');
  });
});
