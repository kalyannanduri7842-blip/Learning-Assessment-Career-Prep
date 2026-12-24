import { checkRechartsFpsBudget } from '../../modules/sprint26/recharts-fps-budget';

describe('checkRechartsFpsBudget', () => {
  it('passes valid recharts_fps_budget_val readings within [30, 120] fps', () => {
    const res = checkRechartsFpsBudget({ targetId: 'frontend-26-a', reading: 75.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 120 and validates bounds', () => {
    expect(checkRechartsFpsBudget({ targetId: 'frontend-26-b', reading: 142.5 }).passed).toBe(false);
    expect(() => checkRechartsFpsBudget({ targetId: '', reading: 75.0 })).toThrow('targetId');
    expect(() => checkRechartsFpsBudget({ targetId: 'frontend-26-c', reading: -2 })).toThrow('recharts_fps_budget_val');
  });
});
