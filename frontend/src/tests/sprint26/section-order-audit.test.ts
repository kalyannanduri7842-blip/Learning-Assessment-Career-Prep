import { checkSectionOrderAudit } from '../../modules/sprint26/section-order-audit';

describe('checkSectionOrderAudit', () => {
  it('passes valid section_order_audit_val readings within [90, 100] pct_valid', () => {
    const res = checkSectionOrderAudit({ targetId: 'resume-26-a', reading: 95.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 100 and validates bounds', () => {
    expect(checkSectionOrderAudit({ targetId: 'resume-26-b', reading: 104.0 }).passed).toBe(false);
    expect(() => checkSectionOrderAudit({ targetId: '', reading: 95.0 })).toThrow('targetId');
    expect(() => checkSectionOrderAudit({ targetId: 'resume-26-c', reading: -2 })).toThrow('section_order_audit_val');
  });
});
