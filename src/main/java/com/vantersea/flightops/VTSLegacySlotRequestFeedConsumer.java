package com.vantersea.flightops;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;

/** Consumes the vts.legacy-slot-request-feed topic. */
public final class VTSLegacySlotRequestFeedConsumer {
    private final VTSFlightopsFacade facade;

    public VTSLegacySlotRequestFeedConsumer(VTSFlightopsFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_LEGACY_SLOT_REQUEST_FEED)
    public String onMessage(String payload) {
        return facade.handleSlotRequest(payload, 3L);
    }
}
