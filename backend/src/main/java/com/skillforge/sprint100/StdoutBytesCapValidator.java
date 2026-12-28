package com.skillforge.sprint100;

import java.util.Objects;

public final class StdoutBytesCapValidator {

    public record StdoutBytesCapOutcome(
        String subjectId,
        double normalizedValue,
        boolean compliant,
        double marginToCeiling,
        String unit
    ) {}

    public StdoutBytesCapOutcome verify(String subjectId, double rawValue, double weightDeltaPct) {
        Objects.requireNonNull(subjectId, "subjectId must not be null");
        if (subjectId.isBlank()) {
            throw new IllegalArgumentException("subjectId must not be blank");
        }
        if (!Double.isFinite(rawValue) || rawValue < 0.0 || weightDeltaPct < -40.0) {
            throw new IllegalArgumentException("Invalid threshold input for StdoutBytesCap");
        }
        double normalized = Math.round((rawValue * (1.0 + weightDeltaPct / 100.0)) * 100.0) / 100.0;
        boolean ok = normalized >= 0 && normalized <= 65536;
        double margin = Math.round((65536 - normalized) * 100.0) / 100.0;
        return new StdoutBytesCapOutcome(subjectId.trim(), normalized, ok, margin, "bytes");
    }
}
