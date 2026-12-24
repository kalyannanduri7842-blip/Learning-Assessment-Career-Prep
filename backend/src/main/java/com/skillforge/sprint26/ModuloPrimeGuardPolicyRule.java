package com.skillforge.sprint26;

import java.util.Objects;

public final class ModuloPrimeGuardPolicyRule {

    public record ModuloPrimeGuardVerdict(
        String targetId,
        double adjustedReading,
        boolean withinPolicy,
        double deltaToLimit,
        String unit
    ) {}

    public ModuloPrimeGuardVerdict evaluate(String targetId, double measuredReading, double factorPct) {
        Objects.requireNonNull(targetId, "targetId must not be null");
        if (targetId.isBlank()) {
            throw new IllegalArgumentException("targetId must not be blank");
        }
        if (!Double.isFinite(measuredReading) || measuredReading < 0.0 || factorPct < -50.0) {
            throw new IllegalArgumentException("Invalid threshold input for ModuloPrimeGuard");
        }
        double adjusted = Math.round((measuredReading * (1.0 + factorPct / 100.0)) * 100.0) / 100.0;
        boolean ok = adjusted >= 1 && adjusted <= 1000000007;
        double delta = Math.round((1000000007 - adjusted) * 100.0) / 100.0;
        return new ModuloPrimeGuardVerdict(targetId.trim(), adjusted, ok, delta, "mod");
    }
}
