import { verifySqliteWalSizeKb } from '../../modules/sprint100/sqlite-wal-size-kb';

describe('verifySqliteWalSizeKb', () => {
  it('passes valid sqlite_wal_size_kb_val inside [10, 8192] KB', () => {
    const res = verifySqliteWalSizeKb({ subjectId: 'sql-100-a', measured: 4101.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 8192 and invalid inputs', () => {
    expect(verifySqliteWalSizeKb({ subjectId: 'sql-100-b', measured: 10237.5 }).passed).toBe(false);
    expect(() => verifySqliteWalSizeKb({ subjectId: '', measured: 4101.0 })).toThrow('subjectId');
    expect(() => verifySqliteWalSizeKb({ subjectId: 'sql-100-c', measured: -3 })).toThrow('sqlite_wal_size_kb_val');
  });
});
