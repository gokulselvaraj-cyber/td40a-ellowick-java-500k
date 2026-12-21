package com.vantersea.flightopscargo;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the flightopscargo package. */
public final class VTSFlightopscargoEvents {
    private final VTSFlightopscargoFacade facade;

    public VTSFlightopscargoEvents(VTSFlightopscargoFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_CARGO_CREW_SWAPPED)
    public String onCargoCrewSwapped(String payload) {
        return facade.handleCargoRotation(payload, 3L);
    }

    @Consumes(Topics.VTS_CARGO_BAG_MISHANDLED)
    public String onCargoBagMishandled(String payload) {
        return facade.handleCargoDelayEvent(payload, 5L);
    }

    @Consumes(Topics.VTS_CARGO_TURN_COMPLETED)
    public String onCargoTurnCompleted(String payload) {
        return facade.handleCargoRotation(payload, 5L);
    }

    @Consumes(Topics.VTS_CARGO_PART_FITTED)
    public String onCargoPartFitted(String payload) {
        return facade.handleCargoRotation(payload, 2L);
    }

    @Consumes(Topics.VTS_CARGO_PLAN_FILED)
    public String onCargoPlanFiled(String payload) {
        return facade.handleCargoFlight(payload, 8L);
    }

    @Scheduled(cron = "10 0/55 * * * *")
    public String sweepCargoGateAssignment() {
        return facade.handleCargoGateAssignment("sweep-flightopscargo", 5L);
    }
}
