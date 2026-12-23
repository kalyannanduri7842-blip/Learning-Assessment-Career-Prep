package com.skillforge.sprint25;

import java.util.Objects;

public final class CodingTimeLimitEvaluator {

    public record CodingTimeLimitAssessment(
        String referenceId,
        double observedValue,
        boolean compliant,
        double marginFromCeiling,
        String unit
    ) {}

    public CodingTimeLimitAssessment evaluate(String referenceId, double observedValue, double penaltyFactor) {
        Objects.requireNonNull(referenceId, "referenceId is required");
        if (referenceId.isBlank()) {
            throw new IllegalArgumentException("referenceId must not be blank");
        }
        if (!Double.isFinite(observedValue) || observedValue < 0.0 || penaltyFactor < 0.0) {
            throw new IllegalArgumentException("Invalid numeric input for CodingTimeLimit");
        }
        double effective = Math.round((observedValue * (1.0 + penaltyFactor)) * 100.0) / 100.0;
        boolean compliant = effective >= 10 && effective <= 2000;
        double margin = Math.round((2000 - effective) * 100.0) / 100.0;
        return new CodingTimeLimitAssessment(referenceId.trim(), effective, compliant, margin, "ms");
    }
}
