package com.vantersea.flightopscharter;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;
import com.vantersea.contracts.Scheduled;

/** Message consumers and timers of the flightopscharter package. */
public final class VTSFlightopscharterEvents {
    private final VTSFlightopscharterFacade facade;

    public VTSFlightopscharterEvents(VTSFlightopscharterFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_CHARTER_CREW_SWAPPED)
    public String onCharterCrewSwapped(String payload) {
        return facade.handleCharterAircraft(payload, 5L);
    }

    @Consumes(Topics.VTS_CHARTER_BAG_MISHANDLED)
    public String onCharterBagMishandled(String payload) {
        return facade.handleCharterAircraft(payload, 7L);
    }

    @Consumes(Topics.VTS_CHARTER_TURN_COMPLETED)
    public String onCharterTurnCompleted(String payload) {
        return facade.handleCharterDelayEvent(payload, 7L);
    }

    @Consumes(Topics.VTS_CHARTER_PART_FITTED)
    public String onCharterPartFitted(String payload) {
        return facade.handleCharterRotation(payload, 4L);
    }

    @Consumes(Topics.VTS_CHARTER_PLAN_FILED)
    public String onCharterPlanFiled(String payload) {
        return facade.handleCharterAircraft(payload, 3L);
    }

    @Scheduled(cron = "20 0/50 * * * *")
    public String sweepCharterGateAssignment() {
        return facade.handleCharterGateAssignment("sweep-flightopscharter", 5L);
    }
}
