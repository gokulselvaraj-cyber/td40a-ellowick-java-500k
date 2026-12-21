package com.vantersea.baggagecharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the baggagecharter package. */
public final class VTSBaggagecharterEvents {
    private final VTSBaggagecharterFacade facade;

    public VTSBaggagecharterEvents(VTSBaggagecharterFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_CHARTER_GATE_CHANGED)
    public String onCharterGateChanged(String payload) {
        return facade.handleCharterBaggageItem(payload, 5L);
    }

    @Scheduled(cron = "22 0/5 * * * *")
    public String sweepCharterTransferBag() {
        return facade.handleCharterTransferBag("sweep-baggagecharter", 5L);
    }
}
