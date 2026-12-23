package com.skillforge.sprint25;

import java.util.Objects;

public final class EloKfactorStepEvaluator {

    public record EloKfactorStepAssessment(
        String referenceId,
        double observedValue,
        boolean compliant,
        double marginFromCeiling,
        String unit
    ) {}

    public EloKfactorStepAssessment evaluate(String referenceId, double observedValue, double penaltyFactor) {
        Objects.requireNonNull(referenceId, "referenceId is required");
        if (referenceId.isBlank()) {
            throw new IllegalArgumentException("referenceId must not be blank");
        }
        if (!Double.isFinite(observedValue) || observedValue < 0.0 || penaltyFactor < 0.0) {
            throw new IllegalArgumentException("Invalid numeric input for EloKfactorStep");
        }
        double effective = Math.round((observedValue * (1.0 + penaltyFactor)) * 100.0) / 100.0;
        boolean compliant = effective >= 1 && effective <= 64;
        double margin = Math.round((64 - effective) * 100.0) / 100.0;
        return new EloKfactorStepAssessment(referenceId.trim(), effective, compliant, margin, "elo_delta");
    }
}
