import { checkMigrationLockWait } from '../../modules/sprint26/migration-lock-wait';

describe('checkMigrationLockWait', () => {
  it('passes valid migration_lock_wait_val readings within [50, 3000] ms', () => {
    const res = checkMigrationLockWait({ targetId: 'db-26-a', reading: 1525.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 3000 and validates bounds', () => {
    expect(checkMigrationLockWait({ targetId: 'db-26-b', reading: 3737.5 }).passed).toBe(false);
    expect(() => checkMigrationLockWait({ targetId: '', reading: 1525.0 })).toThrow('targetId');
    expect(() => checkMigrationLockWait({ targetId: 'db-26-c', reading: -2 })).toThrow('migration_lock_wait_val');
  });
});
