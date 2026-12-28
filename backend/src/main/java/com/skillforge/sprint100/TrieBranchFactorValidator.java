package com.skillforge.sprint100;

import java.util.Objects;

public final class TrieBranchFactorValidator {

    public record TrieBranchFactorOutcome(
        String subjectId,
        double normalizedValue,
        boolean compliant,
        double marginToCeiling,
        String unit
    ) {}

    public TrieBranchFactorOutcome verify(String subjectId, double rawValue, double weightDeltaPct) {
        Objects.requireNonNull(subjectId, "subjectId must not be null");
        if (subjectId.isBlank()) {
            throw new IllegalArgumentException("subjectId must not be blank");
        }
        if (!Double.isFinite(rawValue) || rawValue < 0.0 || weightDeltaPct < -40.0) {
            throw new IllegalArgumentException("Invalid threshold input for TrieBranchFactor");
        }
        double normalized = Math.round((rawValue * (1.0 + weightDeltaPct / 100.0)) * 100.0) / 100.0;
        boolean ok = normalized >= 2 && normalized <= 64;
        double margin = Math.round((64 - normalized) * 100.0) / 100.0;
        return new TrieBranchFactorOutcome(subjectId.trim(), normalized, ok, margin, "edges");
    }
}
