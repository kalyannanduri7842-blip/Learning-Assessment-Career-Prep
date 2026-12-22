import { kafkaPartitionLagCurriculumBank, evaluateKafkaPartitionLagMastery, scoreKafkaPartitionLagConsumerGroupRebalanceSignal } from '../../curriculum/eventstreaming/kafka-partition-lag';
import { tokenBucketLimiterCurriculumBank, evaluateTokenBucketLimiterMastery, scoreTokenBucketLimiterSlidingLogRedisSignal } from '../../curriculum/eventstreaming/token-bucket-limiter';
import { sagaOutboxRelayCurriculumBank, evaluateSagaOutboxRelayMastery, scoreSagaOutboxRelayTransactionalOutboxSignal } from '../../curriculum/eventstreaming/saga-outbox-relay';
import { backpressureCircuitCurriculumBank, evaluateBackpressureCircuitMastery, scoreBackpressureCircuitHalfOpenProbeSignal } from '../../curriculum/eventstreaming/backpressure-circuit';
import { websocketFanoutPubCurriculumBank, evaluateWebsocketFanoutPubMastery, scoreWebsocketFanoutPubPresenceHeartbeatSignal } from '../../curriculum/eventstreaming/websocket-fanout-pub';

describe('SkillForge eventstreaming curriculum modules', () => {
  it('evaluates KafkaPartitionLag mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of kafkaPartitionLagCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateKafkaPartitionLagMastery(scores);
    expect(passed.totalNodes).toBe(kafkaPartitionLagCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = kafkaPartitionLagCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateKafkaPartitionLagMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreKafkaPartitionLagConsumerGroupRebalanceSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates TokenBucketLimiter mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of tokenBucketLimiterCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateTokenBucketLimiterMastery(scores);
    expect(passed.totalNodes).toBe(tokenBucketLimiterCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = tokenBucketLimiterCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateTokenBucketLimiterMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreTokenBucketLimiterSlidingLogRedisSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates SagaOutboxRelay mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of sagaOutboxRelayCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateSagaOutboxRelayMastery(scores);
    expect(passed.totalNodes).toBe(sagaOutboxRelayCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = sagaOutboxRelayCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateSagaOutboxRelayMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreSagaOutboxRelayTransactionalOutboxSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates BackpressureCircuit mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of backpressureCircuitCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateBackpressureCircuitMastery(scores);
    expect(passed.totalNodes).toBe(backpressureCircuitCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = backpressureCircuitCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateBackpressureCircuitMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreBackpressureCircuitHalfOpenProbeSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates WebsocketFanoutPub mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of websocketFanoutPubCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateWebsocketFanoutPubMastery(scores);
    expect(passed.totalNodes).toBe(websocketFanoutPubCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = websocketFanoutPubCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateWebsocketFanoutPubMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreWebsocketFanoutPubPresenceHeartbeatSignal(95, 100, 1)).toBeLessThan(95);
  });
});
