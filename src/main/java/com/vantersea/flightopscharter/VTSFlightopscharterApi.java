package com.vantersea.flightopscharter;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the flightopscharter package. */
public final class VTSFlightopscharterApi {
    private final VTSFlightopscharterFacade facade;

    public VTSFlightopscharterApi(VTSFlightopscharterFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/flightopscharter/charter-flight/process")
    public String routeCharterFlight(String caseId, long units) {
        return facade.handleCharterFlight(caseId, units);
    }

    @Route(method = "POST", path = "/flightopscharter/charter-rotation/process")
    public String routeCharterRotation(String caseId, long units) {
        return facade.handleCharterRotation(caseId, units);
    }

    @Route(method = "POST", path = "/flightopscharter/charter-aircraft/process")
    public String routeCharterAircraft(String caseId, long units) {
        return facade.handleCharterAircraft(caseId, units);
    }

    @Route(method = "POST", path = "/flightopscharter/charter-gate-assignment/process")
    public String routeCharterGateAssignment(String caseId, long units) {
        return facade.handleCharterGateAssignment(caseId, units);
    }

    @Route(method = "POST", path = "/flightopscharter/charter-delay-event/process")
    public String routeCharterDelayEvent(String caseId, long units) {
        return facade.handleCharterDelayEvent(caseId, units);
    }

    @Route(method = "POST", path = "/flightopscharter/charter-slot-request/process")
    public String routeCharterSlotRequest(String caseId, long units) {
        return facade.handleCharterSlotRequest(caseId, units);
    }
}
