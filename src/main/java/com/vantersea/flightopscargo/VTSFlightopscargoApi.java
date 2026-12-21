package com.vantersea.flightopscargo;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the flightopscargo package. */
public final class VTSFlightopscargoApi {
    private final VTSFlightopscargoFacade facade;

    public VTSFlightopscargoApi(VTSFlightopscargoFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/flightopscargo/cargo-flight/process")
    public String routeCargoFlight(String caseId, long units) {
        return facade.handleCargoFlight(caseId, units);
    }

    @Route(method = "POST", path = "/flightopscargo/cargo-rotation/process")
    public String routeCargoRotation(String caseId, long units) {
        return facade.handleCargoRotation(caseId, units);
    }

    @Route(method = "POST", path = "/flightopscargo/cargo-aircraft/process")
    public String routeCargoAircraft(String caseId, long units) {
        return facade.handleCargoAircraft(caseId, units);
    }

    @Route(method = "POST", path = "/flightopscargo/cargo-gate-assignment/process")
    public String routeCargoGateAssignment(String caseId, long units) {
        return facade.handleCargoGateAssignment(caseId, units);
    }

    @Route(method = "POST", path = "/flightopscargo/cargo-delay-event/process")
    public String routeCargoDelayEvent(String caseId, long units) {
        return facade.handleCargoDelayEvent(caseId, units);
    }

    @Route(method = "POST", path = "/flightopscargo/cargo-slot-request/process")
    public String routeCargoSlotRequest(String caseId, long units) {
        return facade.handleCargoSlotRequest(caseId, units);
    }
}
