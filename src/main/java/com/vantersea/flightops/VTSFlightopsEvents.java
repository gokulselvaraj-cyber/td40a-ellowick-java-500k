package com.vantersea.flightops;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the flightops package. */
public final class VTSFlightopsEvents {
    private final VTSFlightopsFacade facade;

    public VTSFlightopsEvents(VTSFlightopsFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_CREW_SWAPPED)
    public String onCrewSwapped(String payload) {
        return facade.handleSlotRequest(payload, 4L);
    }

    @Consumes(Topics.VTS_BAG_MISHANDLED)
    public String onBagMishandled(String payload) {
        return facade.handleGateAssignment(payload, 6L);
    }

    @Consumes(Topics.VTS_TURN_COMPLETED)
    public String onTurnCompleted(String payload) {
        return facade.handleRotation(payload, 6L);
    }

    @Consumes(Topics.VTS_PART_FITTED)
    public String onPartFitted(String payload) {
        return facade.handleDelayEvent(payload, 3L);
    }

    @Consumes(Topics.VTS_PLAN_FILED)
    public String onPlanFiled(String payload) {
        return facade.handleGateAssignment(payload, 2L);
    }

    @Scheduled(cron = "0 0/5 * * * *")
    public String sweepGateAssignment() {
        return facade.handleGateAssignment("sweep-flightops", 5L);
    }
}
