package com.vantersea.turnaroundcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the turnaroundcharter package. */
public final class VTSTurnaroundcharterEvents {
    private final VTSTurnaroundcharterFacade facade;

    public VTSTurnaroundcharterEvents(VTSTurnaroundcharterFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_CHARTER_ASSIST_REQUESTED)
    public String onCharterAssistRequested(String payload) {
        return facade.handleCharterCateringOrder(payload, 2L);
    }

    @Scheduled(cron = "23 0/10 * * * *")
    public String sweepCharterDeicingJob() {
        return facade.handleCharterDeicingJob("sweep-turnaroundcharter", 5L);
    }
}
