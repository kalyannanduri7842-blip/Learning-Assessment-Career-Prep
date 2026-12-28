package com.skillforge.sprint100;

import java.util.Objects;

public final class SqliteWalSizeKbValidator {

    public record SqliteWalSizeKbOutcome(
        String subjectId,
        double normalizedValue,
        boolean compliant,
        double marginToCeiling,
        String unit
    ) {}

    public SqliteWalSizeKbOutcome verify(String subjectId, double rawValue, double weightDeltaPct) {
        Objects.requireNonNull(subjectId, "subjectId must not be null");
        if (subjectId.isBlank()) {
            throw new IllegalArgumentException("subjectId must not be blank");
        }
        if (!Double.isFinite(rawValue) || rawValue < 0.0 || weightDeltaPct < -40.0) {
            throw new IllegalArgumentException("Invalid threshold input for SqliteWalSizeKb");
        }
        double normalized = Math.round((rawValue * (1.0 + weightDeltaPct / 100.0)) * 100.0) / 100.0;
        boolean ok = normalized >= 10 && normalized <= 8192;
        double margin = Math.round((8192 - normalized) * 100.0) / 100.0;
        return new SqliteWalSizeKbOutcome(subjectId.trim(), normalized, ok, margin, "KB");
    }
}
