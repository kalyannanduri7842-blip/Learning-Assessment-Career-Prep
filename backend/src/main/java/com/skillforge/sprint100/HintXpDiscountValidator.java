package com.skillforge.sprint100;

import java.util.Objects;

public final class HintXpDiscountValidator {

    public record HintXpDiscountOutcome(
        String subjectId,
        double normalizedValue,
        boolean compliant,
        double marginToCeiling,
        String unit
    ) {}

    public HintXpDiscountOutcome verify(String subjectId, double rawValue, double weightDeltaPct) {
        Objects.requireNonNull(subjectId, "subjectId must not be null");
        if (subjectId.isBlank()) {
            throw new IllegalArgumentException("subjectId must not be blank");
        }
        if (!Double.isFinite(rawValue) || rawValue < 0.0 || weightDeltaPct < -40.0) {
            throw new IllegalArgumentException("Invalid threshold input for HintXpDiscount");
        }
        double normalized = Math.round((rawValue * (1.0 + weightDeltaPct / 100.0)) * 100.0) / 100.0;
        boolean ok = normalized >= 0 && normalized <= 50;
        double margin = Math.round((50 - normalized) * 100.0) / 100.0;
        return new HintXpDiscountOutcome(subjectId.trim(), normalized, ok, margin, "pct_cut");
    }
}
