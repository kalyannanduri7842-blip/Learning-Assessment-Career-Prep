package com.skillforge.sprint26;

import java.util.Objects;

public final class HintDecayPenaltyPolicyRule {

    public record HintDecayPenaltyVerdict(
        String targetId,
        double adjustedReading,
        boolean withinPolicy,
        double deltaToLimit,
        String unit
    ) {}

    public HintDecayPenaltyVerdict evaluate(String targetId, double measuredReading, double factorPct) {
        Objects.requireNonNull(targetId, "targetId must not be null");
        if (targetId.isBlank()) {
            throw new IllegalArgumentException("targetId must not be blank");
        }
        if (!Double.isFinite(measuredReading) || measuredReading < 0.0 || factorPct < -50.0) {
            throw new IllegalArgumentException("Invalid threshold input for HintDecayPenalty");
        }
        double adjusted = Math.round((measuredReading * (1.0 + factorPct / 100.0)) * 100.0) / 100.0;
        boolean ok = adjusted >= 0 && adjusted <= 3;
        double delta = Math.round((3 - adjusted) * 100.0) / 100.0;
        return new HintDecayPenaltyVerdict(targetId.trim(), adjusted, ok, delta, "hints_used");
    }
}
