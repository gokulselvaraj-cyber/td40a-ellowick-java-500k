package com.vantersea.baggagecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the baggagecargo package. */
public final class VTSBaggagecargoEvents {
    private final VTSBaggagecargoFacade facade;

    public VTSBaggagecargoEvents(VTSBaggagecargoFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_CARGO_GATE_CHANGED)
    public String onCargoGateChanged(String payload) {
        return facade.handleCargoBaggageItem(payload, 3L);
    }

    @Scheduled(cron = "12 0/10 * * * *")
    public String sweepCargoTransferBag() {
        return facade.handleCargoTransferBag("sweep-baggagecargo", 5L);
    }
}
