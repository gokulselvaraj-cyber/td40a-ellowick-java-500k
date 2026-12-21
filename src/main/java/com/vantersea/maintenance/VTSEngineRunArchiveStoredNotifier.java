package com.vantersea.maintenance;

import com.vantersea.app.Topics;
import com.vantersea.contracts.EventBus;

/** Announces archived EngineRun records. */
public final class VTSEngineRunArchiveStoredNotifier {
    private final EventBus bus;

    public VTSEngineRunArchiveStoredNotifier(EventBus bus) {
        this.bus = bus;
    }

    public void stored(String caseId) {
        bus.publish(Topics.VTS_ENGINE_RUN_ARCHIVE_STORED, caseId);
    }
}
