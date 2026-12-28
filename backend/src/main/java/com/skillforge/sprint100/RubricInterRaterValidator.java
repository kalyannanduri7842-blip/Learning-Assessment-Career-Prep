package com.skillforge.sprint100;

import java.util.Objects;

public final class RubricInterRaterValidator {

    public record RubricInterRaterOutcome(
        String subjectId,
        double normalizedValue,
        boolean compliant,
        double marginToCeiling,
        String unit
    ) {}

    public RubricInterRaterOutcome verify(String subjectId, double rawValue, double weightDeltaPct) {
        Objects.requireNonNull(subjectId, "subjectId must not be null");
        if (subjectId.isBlank()) {
            throw new IllegalArgumentException("subjectId must not be blank");
        }
        if (!Double.isFinite(rawValue) || rawValue < 0.0 || weightDeltaPct < -40.0) {
            throw new IllegalArgumentException("Invalid threshold input for RubricInterRater");
        }
        double normalized = Math.round((rawValue * (1.0 + weightDeltaPct / 100.0)) * 100.0) / 100.0;
        boolean ok = normalized >= 0 && normalized <= 12;
        double margin = Math.round((12 - normalized) * 100.0) / 100.0;
        return new RubricInterRaterOutcome(subjectId.trim(), normalized, ok, margin, "pts_diff");
    }
}
