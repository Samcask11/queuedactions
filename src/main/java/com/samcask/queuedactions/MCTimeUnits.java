package com.samcask.queuedactions;

import java.time.Duration;
import java.time.temporal.Temporal;
import java.time.temporal.TemporalUnit;

public enum MCTimeUnits implements TemporalUnit {
    TICKS("Ticks", Duration.ofNanos(50_000_000)),
    DAYS("MCDays", Duration.ofSeconds(1200));

    private final String name;
    private final Duration duration;

    MCTimeUnits(String name, Duration estimatedDuration) {
        this.name = name;
        this.duration = estimatedDuration;
    }

    public Duration getDuration() {
        return duration;
    }

    public boolean isDurationEstimated() {
        return false;
    }

    public boolean isDateBased() {
        return false;
    }

    public boolean isTimeBased() {
        return true;
    }

    public boolean isSupportedBy(Temporal temporal) {
        return temporal.isSupported(this);
    }

    public <R extends Temporal> R addTo(R temporal, long amount) {
        return (R) temporal.plus(amount, this);
    }

    public long between(Temporal temporal1Inclusive, Temporal temporal2Exclusive) {
        return temporal1Inclusive.until(temporal2Exclusive, this);
    }

    public String toString() {
        return name;
    }
}