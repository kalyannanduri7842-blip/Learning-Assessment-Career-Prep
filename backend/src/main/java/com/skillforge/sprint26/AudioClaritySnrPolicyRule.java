package com.skillforge.sprint26;

import java.util.Objects;

public final class AudioClaritySnrPolicyRule {

    public record AudioClaritySnrVerdict(
        String targetId,
        double adjustedReading,
        boolean withinPolicy,
        double deltaToLimit,
        String unit
    ) {}

    public AudioClaritySnrVerdict evaluate(String targetId, double measuredReading, double factorPct) {
        Objects.requireNonNull(targetId, "targetId must not be null");
        if (targetId.isBlank()) {
            throw new IllegalArgumentException("targetId must not be blank");
        }
        if (!Double.isFinite(measuredReading) || measuredReading < 0.0 || factorPct < -50.0) {
            throw new IllegalArgumentException("Invalid threshold input for AudioClaritySnr");
        }
        double adjusted = Math.round((measuredReading * (1.0 + factorPct / 100.0)) * 100.0) / 100.0;
        boolean ok = adjusted >= 15 && adjusted <= 60;
        double delta = Math.round((60 - adjusted) * 100.0) / 100.0;
        return new AudioClaritySnrVerdict(targetId.trim(), adjusted, ok, delta, "db_snr");
    }
}
