package com.skillforge.sprint100;

import java.util.Objects;

public final class PdfFileWeightKbValidator {

    public record PdfFileWeightKbOutcome(
        String subjectId,
        double normalizedValue,
        boolean compliant,
        double marginToCeiling,
        String unit
    ) {}

    public PdfFileWeightKbOutcome verify(String subjectId, double rawValue, double weightDeltaPct) {
        Objects.requireNonNull(subjectId, "subjectId must not be null");
        if (subjectId.isBlank()) {
            throw new IllegalArgumentException("subjectId must not be blank");
        }
        if (!Double.isFinite(rawValue) || rawValue < 0.0 || weightDeltaPct < -40.0) {
            throw new IllegalArgumentException("Invalid threshold input for PdfFileWeightKb");
        }
        double normalized = Math.round((rawValue * (1.0 + weightDeltaPct / 100.0)) * 100.0) / 100.0;
        boolean ok = normalized >= 15 && normalized <= 2048;
        double margin = Math.round((2048 - normalized) * 100.0) / 100.0;
        return new PdfFileWeightKbOutcome(subjectId.trim(), normalized, ok, margin, "KB");
    }
}
