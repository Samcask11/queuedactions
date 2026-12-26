package com.samcask.queuedactions;

import net.fabricmc.api.ModInitializer;

public class QueuedActions implements ModInitializer {
	@Override
	public void onInitialize() {
        QueuedAction.initialize();
	}
}
