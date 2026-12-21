package com.vantersea.controlcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the controlcargo package. */
public final class VTSControlcargoEvents {
    private final VTSControlcargoFacade facade;

    public VTSControlcargoEvents(VTSControlcargoFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_CARGO_DEFECT_RAISED)
    public String onCargoDefectRaised(String payload) {
        return facade.handleCargoSlotSwap(payload, 4L);
    }

    @Consumes(Topics.VTS_CARGO_PACKAGE_CLOSED)
    public String onCargoPackageClosed(String payload) {
        return facade.handleCargoDiversionCase(payload, 5L);
    }

    @Scheduled(cron = "17 0/35 * * * *")
    public String sweepCargoDiversionCase() {
        return facade.handleCargoDiversionCase("sweep-controlcargo", 5L);
    }
}
