import { checkRecursionStackDepth } from '../../modules/sprint26/recursion-stack-depth';

describe('checkRecursionStackDepth', () => {
  it('passes valid recursion_stack_depth_val readings within [1, 1024] frames', () => {
    const res = checkRecursionStackDepth({ targetId: 'dsa-26-a', reading: 512.5 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 1024 and validates bounds', () => {
    expect(checkRecursionStackDepth({ targetId: 'dsa-26-b', reading: 1279.75 }).passed).toBe(false);
    expect(() => checkRecursionStackDepth({ targetId: '', reading: 512.5 })).toThrow('targetId');
    expect(() => checkRecursionStackDepth({ targetId: 'dsa-26-c', reading: -2 })).toThrow('recursion_stack_depth_val');
  });
});
