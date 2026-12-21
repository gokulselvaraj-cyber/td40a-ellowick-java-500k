package com.vantersea.turnaroundcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the turnaroundcargo package. */
public final class VTSTurnaroundcargoEvents {
    private final VTSTurnaroundcargoFacade facade;

    public VTSTurnaroundcargoEvents(VTSTurnaroundcargoFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_CARGO_ASSIST_REQUESTED)
    public String onCargoAssistRequested(String payload) {
        return facade.handleCargoPushbackRequest(payload, 7L);
    }

    @Scheduled(cron = "13 0/15 * * * *")
    public String sweepCargoDeicingJob() {
        return facade.handleCargoDeicingJob("sweep-turnaroundcargo", 5L);
    }
}
