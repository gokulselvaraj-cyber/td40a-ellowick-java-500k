package com.vantersea.crewcharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the crewcharter package. */
public final class VTSCrewcharterEvents {
    private final VTSCrewcharterFacade facade;

    public VTSCrewcharterEvents(VTSCrewcharterFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_CHARTER_FLIGHT_DELAYED)
    public String onCharterFlightDelayed(String payload) {
        return facade.handleCharterCrewMember(payload, 7L);
    }

    @Consumes(Topics.VTS_CHARTER_FUEL_DISPATCHED)
    public String onCharterFuelDispatched(String payload) {
        return facade.handleCharterCrewMember(payload, 8L);
    }

    @Scheduled(cron = "21 0/55 * * * *")
    public String sweepCharterTrainingRecord() {
        return facade.handleCharterTrainingRecord("sweep-crewcharter", 5L);
    }
}
