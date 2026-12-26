package com.samcask.queuedactions;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.temporal.TemporalUnit;

public class QueuedRealTimeAction extends QueuedAction {
    LocalDateTime actionTime;

    LocalDateTime pauseTime;

    public QueuedRealTimeAction(Runnable action, LocalDateTime actionTime, LocalDateTime now) {
        super(action);
        this.actionTime = actionTime;
        if (now.isEqual(actionTime)) action.run();
        if (now.isAfter(actionTime) || now.isEqual(actionTime)) finished = true;
    }

    public QueuedRealTimeAction(Runnable action, LocalDateTime actionTime) {
        this(action, actionTime, LocalDateTime.now());
    }

    private QueuedRealTimeAction(Runnable action, Duration delay, LocalDateTime now) {
        this(action, now.plus(delay), now);
    }

    public QueuedRealTimeAction(Runnable action, Duration delay) {
        this(action, delay, LocalDateTime.now());
    }

    public QueuedRealTimeAction(Runnable action, long delay, TemporalUnit unit) {
        this(action, Duration.of(delay, unit));
    }

    public void pause() {
        if (finished || paused) return;

        super.pause();
        pauseTime = LocalDateTime.now();
    }

    public void resume() {
        if (finished || !paused) return;

        super.resume();
        actionTime = actionTime.plus(Duration.between(pauseTime, LocalDateTime.now()));
    }

    public void addDelay(Duration delay) {
        if (finished) return;

        actionTime = actionTime.plus(delay);
    }

    protected boolean ready() {
        LocalDateTime now = LocalDateTime.now();
        return now.isAfter(actionTime) || now.isEqual(actionTime);
    }
}
