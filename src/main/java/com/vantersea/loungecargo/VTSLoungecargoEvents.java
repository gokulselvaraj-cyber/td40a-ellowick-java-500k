package com.vantersea.loungecargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the loungecargo package. */
public final class VTSLoungecargoEvents {
    private final VTSLoungecargoFacade facade;

    public VTSLoungecargoEvents(VTSLoungecargoFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_CARGO_DIVERSION_OPENED)
    public String onCargoDiversionOpened(String payload) {
        return facade.handleCargoUnaccompaniedMinor(payload, 7L);
    }

    @Consumes(Topics.VTS_CARGO_MEMBER_UPGRADED)
    public String onCargoMemberUpgraded(String payload) {
        return facade.handleCargoLoungeVisit(payload, 6L);
    }

    @Scheduled(cron = "18 0/40 * * * *")
    public String sweepCargoDeniedBoarding() {
        return facade.handleCargoDeniedBoarding("sweep-loungecargo", 5L);
    }
}
