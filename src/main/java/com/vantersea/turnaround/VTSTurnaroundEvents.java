package com.vantersea.turnaround;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the turnaround package. */
public final class VTSTurnaroundEvents {
    private final VTSTurnaroundFacade facade;

    public VTSTurnaroundEvents(VTSTurnaroundFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_ASSIST_REQUESTED)
    public String onAssistRequested(String payload) {
        return facade.handlePushbackRequest(payload, 8L);
    }

    @Scheduled(cron = "3 0/20 * * * *")
    public String sweepDeicingJob() {
        return facade.handleDeicingJob("sweep-turnaround", 5L);
    }
}
