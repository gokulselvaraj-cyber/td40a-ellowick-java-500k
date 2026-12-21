package com.vantersea.control;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the control package. */
public final class VTSControlEvents {
    private final VTSControlFacade facade;

    public VTSControlEvents(VTSControlFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_DEFECT_RAISED)
    public String onDefectRaised(String payload) {
        return facade.handleWeatherBrief(payload, 5L);
    }

    @Consumes(Topics.VTS_PACKAGE_CLOSED)
    public String onPackageClosed(String payload) {
        return facade.handleDiversionCase(payload, 6L);
    }

    @Scheduled(cron = "7 0/40 * * * *")
    public String sweepDiversionCase() {
        return facade.handleDiversionCase("sweep-control", 5L);
    }
}
