package com.vantersea.turnaround;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the turnaround package. */
public final class VTSTurnaroundApi {
    private final VTSTurnaroundFacade facade;

    public VTSTurnaroundApi(VTSTurnaroundFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/turnaround/turnaround-task/process")
    public String routeTurnaroundTask(String caseId, long units) {
        return facade.handleTurnaroundTask(caseId, units);
    }

    @Route(method = "POST", path = "/turnaround/fuel-order/process")
    public String routeFuelOrder(String caseId, long units) {
        return facade.handleFuelOrder(caseId, units);
    }

    @Route(method = "POST", path = "/turnaround/catering-order/process")
    public String routeCateringOrder(String caseId, long units) {
        return facade.handleCateringOrder(caseId, units);
    }

    @Route(method = "POST", path = "/turnaround/deicing-job/process")
    public String routeDeicingJob(String caseId, long units) {
        return facade.handleDeicingJob(caseId, units);
    }

    @Route(method = "POST", path = "/turnaround/pushback-request/process")
    public String routePushbackRequest(String caseId, long units) {
        return facade.handlePushbackRequest(caseId, units);
    }

    @Route(method = "POST", path = "/turnaround/ground-vehicle/process")
    public String routeGroundVehicle(String caseId, long units) {
        return facade.handleGroundVehicle(caseId, units);
    }
}
