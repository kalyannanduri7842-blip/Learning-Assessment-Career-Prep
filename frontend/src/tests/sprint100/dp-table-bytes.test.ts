import { verifyDpTableBytes } from '../../modules/sprint100/dp-table-bytes';

describe('verifyDpTableBytes', () => {
  it('passes valid dp_table_bytes_val inside [1, 128] MB', () => {
    const res = verifyDpTableBytes({ subjectId: 'dsa-100-a', measured: 64.5 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 128 and invalid inputs', () => {
    expect(verifyDpTableBytes({ subjectId: 'dsa-100-b', measured: 159.75 }).passed).toBe(false);
    expect(() => verifyDpTableBytes({ subjectId: '', measured: 64.5 })).toThrow('subjectId');
    expect(() => verifyDpTableBytes({ subjectId: 'dsa-100-c', measured: -3 })).toThrow('dp_table_bytes_val');
  });
});
