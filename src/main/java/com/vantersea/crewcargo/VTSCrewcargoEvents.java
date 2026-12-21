package com.vantersea.crewcargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the crewcargo package. */
public final class VTSCrewcargoEvents {
    private final VTSCrewcargoFacade facade;

    public VTSCrewcargoEvents(VTSCrewcargoFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_CARGO_FLIGHT_DELAYED)
    public String onCargoFlightDelayed(String payload) {
        return facade.handleCargoDutyRoster(payload, 5L);
    }

    @Consumes(Topics.VTS_CARGO_FUEL_DISPATCHED)
    public String onCargoFuelDispatched(String payload) {
        return facade.handleCargoCrewMember(payload, 6L);
    }

    @Scheduled(cron = "11 0/5 * * * *")
    public String sweepCargoTrainingRecord() {
        return facade.handleCargoTrainingRecord("sweep-crewcargo", 5L);
    }
}
