package com.samcask.queuedactions;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public abstract class QueuedAction {
    static final List<QueuedAction> queuedActions = new ArrayList<>();

    protected Runnable action;
    protected boolean finished;
    protected boolean paused;

    public static void initialize() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            tickActions();
        });
    }

    private static void tickActions() {
        for (int i = queuedActions.size() - 1; i >= 0; i--) {
            if (queuedActions.get(i).finished) queuedActions.remove(i);
            else queuedActions.get(i).tick();
        }
    }

    protected QueuedAction(Runnable action) {
        this.action = action;
        queuedActions.add(this);
    }

    public void tick() {
        if (finished || paused) return;

        if (ready()) {
            action.run();
            finished = true;
        }
    }

    public void cancel() {
        finished = true;
    }

    public void pause() {
        paused = true;
    }

    public void resume() {
        paused = false;
    }

    public abstract void addDelay(Duration delay);

    protected abstract boolean ready();
}