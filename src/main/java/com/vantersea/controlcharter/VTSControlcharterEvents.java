package com.vantersea.controlcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the controlcharter package. */
public final class VTSControlcharterEvents {
    private final VTSControlcharterFacade facade;

    public VTSControlcharterEvents(VTSControlcharterFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_CHARTER_DEFECT_RAISED)
    public String onCharterDefectRaised(String payload) {
        return facade.handleCharterSlotSwap(payload, 6L);
    }

    @Consumes(Topics.VTS_CHARTER_PACKAGE_CLOSED)
    public String onCharterPackageClosed(String payload) {
        return facade.handleCharterAirspaceNotice(payload, 7L);
    }

    @Scheduled(cron = "27 0/30 * * * *")
    public String sweepCharterDiversionCase() {
        return facade.handleCharterDiversionCase("sweep-controlcharter", 5L);
    }
}
