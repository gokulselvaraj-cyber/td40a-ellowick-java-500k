package com.vantersea.flightops;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the flightops package. */
public final class VTSFlightopsApi {
    private final VTSFlightopsFacade facade;

    public VTSFlightopsApi(VTSFlightopsFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/flightops/flight/process")
    public String routeFlight(String caseId, long units) {
        return facade.handleFlight(caseId, units);
    }

    @Route(method = "POST", path = "/flightops/rotation/process")
    public String routeRotation(String caseId, long units) {
        return facade.handleRotation(caseId, units);
    }

    @Route(method = "POST", path = "/flightops/aircraft/process")
    public String routeAircraft(String caseId, long units) {
        return facade.handleAircraft(caseId, units);
    }

    @Route(method = "POST", path = "/flightops/gate-assignment/process")
    public String routeGateAssignment(String caseId, long units) {
        return facade.handleGateAssignment(caseId, units);
    }

    @Route(method = "POST", path = "/flightops/delay-event/process")
    public String routeDelayEvent(String caseId, long units) {
        return facade.handleDelayEvent(caseId, units);
    }

    @Route(method = "POST", path = "/flightops/slot-request/process")
    public String routeSlotRequest(String caseId, long units) {
        return facade.handleSlotRequest(caseId, units);
    }
}
