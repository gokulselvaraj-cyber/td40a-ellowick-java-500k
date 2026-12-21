package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the turnaroundcharter package. */
public final class VTSTurnaroundcharterApi {
    private final VTSTurnaroundcharterFacade facade;

    public VTSTurnaroundcharterApi(VTSTurnaroundcharterFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/turnaroundcharter/charter-turnaround-task/process")
    public String routeCharterTurnaroundTask(String caseId, long units) {
        return facade.handleCharterTurnaroundTask(caseId, units);
    }

    @Route(method = "POST", path = "/turnaroundcharter/charter-fuel-order/process")
    public String routeCharterFuelOrder(String caseId, long units) {
        return facade.handleCharterFuelOrder(caseId, units);
    }

    @Route(method = "POST", path = "/turnaroundcharter/charter-catering-order/process")
    public String routeCharterCateringOrder(String caseId, long units) {
        return facade.handleCharterCateringOrder(caseId, units);
    }

    @Route(method = "POST", path = "/turnaroundcharter/charter-deicing-job/process")
    public String routeCharterDeicingJob(String caseId, long units) {
        return facade.handleCharterDeicingJob(caseId, units);
    }

    @Route(method = "POST", path = "/turnaroundcharter/charter-pushback-request/process")
    public String routeCharterPushbackRequest(String caseId, long units) {
        return facade.handleCharterPushbackRequest(caseId, units);
    }

    @Route(method = "POST", path = "/turnaroundcharter/charter-ground-vehicle/process")
    public String routeCharterGroundVehicle(String caseId, long units) {
        return facade.handleCharterGroundVehicle(caseId, units);
    }
}
