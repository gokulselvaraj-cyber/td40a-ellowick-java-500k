package com.vantersea.crew;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the crew package. */
public final class VTSCrewEvents {
    private final VTSCrewFacade facade;

    public VTSCrewEvents(VTSCrewFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_FLIGHT_DELAYED)
    public String onFlightDelayed(String payload) {
        return facade.handleDutyRoster(payload, 6L);
    }

    @Consumes(Topics.VTS_FUEL_DISPATCHED)
    public String onFuelDispatched(String payload) {
        return facade.handleCrewPairing(payload, 7L);
    }

    @Scheduled(cron = "1 0/10 * * * *")
    public String sweepTrainingRecord() {
        return facade.handleTrainingRecord("sweep-crew", 5L);
    }
}
