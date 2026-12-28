package com.skillforge.sprint100;

import java.util.Objects;

public final class CompileWallMsValidator {

    public record CompileWallMsOutcome(
        String subjectId,
        double normalizedValue,
        boolean compliant,
        double marginToCeiling,
        String unit
    ) {}

    public CompileWallMsOutcome verify(String subjectId, double rawValue, double weightDeltaPct) {
        Objects.requireNonNull(subjectId, "subjectId must not be null");
        if (subjectId.isBlank()) {
            throw new IllegalArgumentException("subjectId must not be blank");
        }
        if (!Double.isFinite(rawValue) || rawValue < 0.0 || weightDeltaPct < -40.0) {
            throw new IllegalArgumentException("Invalid threshold input for CompileWallMs");
        }
        double normalized = Math.round((rawValue * (1.0 + weightDeltaPct / 100.0)) * 100.0) / 100.0;
        boolean ok = normalized >= 50 && normalized <= 3500;
        double margin = Math.round((3500 - normalized) * 100.0) / 100.0;
        return new CompileWallMsOutcome(subjectId.trim(), normalized, ok, margin, "ms");
    }
}
