package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the turnaroundcargo package. */
public final class VTSTurnaroundcargoApi {
    private final VTSTurnaroundcargoFacade facade;

    public VTSTurnaroundcargoApi(VTSTurnaroundcargoFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/turnaroundcargo/cargo-turnaround-task/process")
    public String routeCargoTurnaroundTask(String caseId, long units) {
        return facade.handleCargoTurnaroundTask(caseId, units);
    }

    @Route(method = "POST", path = "/turnaroundcargo/cargo-fuel-order/process")
    public String routeCargoFuelOrder(String caseId, long units) {
        return facade.handleCargoFuelOrder(caseId, units);
    }

    @Route(method = "POST", path = "/turnaroundcargo/cargo-catering-order/process")
    public String routeCargoCateringOrder(String caseId, long units) {
        return facade.handleCargoCateringOrder(caseId, units);
    }

    @Route(method = "POST", path = "/turnaroundcargo/cargo-deicing-job/process")
    public String routeCargoDeicingJob(String caseId, long units) {
        return facade.handleCargoDeicingJob(caseId, units);
    }

    @Route(method = "POST", path = "/turnaroundcargo/cargo-pushback-request/process")
    public String routeCargoPushbackRequest(String caseId, long units) {
        return facade.handleCargoPushbackRequest(caseId, units);
    }

    @Route(method = "POST", path = "/turnaroundcargo/cargo-ground-vehicle/process")
    public String routeCargoGroundVehicle(String caseId, long units) {
        return facade.handleCargoGroundVehicle(caseId, units);
    }
}
