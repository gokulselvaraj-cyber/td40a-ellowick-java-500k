package com.vantersea.baggage;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the baggage package. */
public final class VTSBaggageEvents {
    private final VTSBaggageFacade facade;

    public VTSBaggageEvents(VTSBaggageFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_GATE_CHANGED)
    public String onGateChanged(String payload) {
        return facade.handleContainer(payload, 4L);
    }

    @Scheduled(cron = "2 0/15 * * * *")
    public String sweepTransferBag() {
        return facade.handleTransferBag("sweep-baggage", 5L);
    }
}
