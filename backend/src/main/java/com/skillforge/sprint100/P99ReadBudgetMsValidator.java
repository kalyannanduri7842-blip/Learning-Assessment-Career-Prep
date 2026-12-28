package com.skillforge.sprint100;

import java.util.Objects;

public final class P99ReadBudgetMsValidator {

    public record P99ReadBudgetMsOutcome(
        String subjectId,
        double normalizedValue,
        boolean compliant,
        double marginToCeiling,
        String unit
    ) {}

    public P99ReadBudgetMsOutcome verify(String subjectId, double rawValue, double weightDeltaPct) {
        Objects.requireNonNull(subjectId, "subjectId must not be null");
        if (subjectId.isBlank()) {
            throw new IllegalArgumentException("subjectId must not be blank");
        }
        if (!Double.isFinite(rawValue) || rawValue < 0.0 || weightDeltaPct < -40.0) {
            throw new IllegalArgumentException("Invalid threshold input for P99ReadBudgetMs");
        }
        double normalized = Math.round((rawValue * (1.0 + weightDeltaPct / 100.0)) * 100.0) / 100.0;
        boolean ok = normalized >= 5 && normalized <= 120;
        double margin = Math.round((120 - normalized) * 100.0) / 100.0;
        return new P99ReadBudgetMsOutcome(subjectId.trim(), normalized, ok, margin, "ms");
    }
}
