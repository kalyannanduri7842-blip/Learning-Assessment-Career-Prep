import { verifyColdTopicDecay } from '../../modules/sprint100/cold-topic-decay';

describe('verifyColdTopicDecay', () => {
  it('passes valid cold_topic_decay_val inside [0, 20] pct_decay', () => {
    const res = verifyColdTopicDecay({ subjectId: 'adaptive-100-a', measured: 10.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 20 and invalid inputs', () => {
    expect(verifyColdTopicDecay({ subjectId: 'adaptive-100-b', measured: 25.0 }).passed).toBe(false);
    expect(() => verifyColdTopicDecay({ subjectId: '', measured: 10.0 })).toThrow('subjectId');
    expect(() => verifyColdTopicDecay({ subjectId: 'adaptive-100-c', measured: -3 })).toThrow('cold_topic_decay_val');
  });
});
