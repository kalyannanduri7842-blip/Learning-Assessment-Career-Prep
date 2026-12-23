package com.skillforge.sprint25;

import java.util.Objects;

public final class StreakXpThrottleEvaluator {

    public record StreakXpThrottleAssessment(
        String referenceId,
        double observedValue,
        boolean compliant,
        double marginFromCeiling,
        String unit
    ) {}

    public StreakXpThrottleAssessment evaluate(String referenceId, double observedValue, double penaltyFactor) {
        Objects.requireNonNull(referenceId, "referenceId is required");
        if (referenceId.isBlank()) {
            throw new IllegalArgumentException("referenceId must not be blank");
        }
        if (!Double.isFinite(observedValue) || observedValue < 0.0 || penaltyFactor < 0.0) {
            throw new IllegalArgumentException("Invalid numeric input for StreakXpThrottle");
        }
        double effective = Math.round((observedValue * (1.0 + penaltyFactor)) * 100.0) / 100.0;
        boolean compliant = effective >= 0 && effective <= 1200;
        double margin = Math.round((1200 - effective) * 100.0) / 100.0;
        return new StreakXpThrottleAssessment(referenceId.trim(), effective, compliant, margin, "xp");
    }
}
