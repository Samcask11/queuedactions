package com.samcask.queuedactions;

import java.time.Duration;
import java.time.temporal.TemporalUnit;

public class QueuedTickAction extends QueuedAction {
    long tickDelay;

    public QueuedTickAction(Runnable action, long tickDelay) {
        super(action);
        this.tickDelay = tickDelay;
        if (tickDelay == 0) action.run();
        if (ready()) finished = true;
    }

    public QueuedTickAction(Runnable action, Duration delay) {
        this(action, delay.get(MCTimeUnits.TICKS));
    }

    public QueuedTickAction(Runnable action, long delay, TemporalUnit unit) {
        this(action, Duration.of(delay, unit));
    }

    public void tick() {
        tickDelay--;
        super.tick();
    }

    public void addDelay(Duration delay) {
        if (finished) return;

        tickDelay += delay.get(MCTimeUnits.TICKS);
    }

    protected boolean ready() {
        return tickDelay <= 0;
    }
}
