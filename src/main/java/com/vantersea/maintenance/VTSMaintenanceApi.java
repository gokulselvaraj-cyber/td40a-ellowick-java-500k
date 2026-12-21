package com.vantersea.maintenance;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the maintenance package. */
public final class VTSMaintenanceApi {
    private final VTSMaintenanceFacade facade;

    public VTSMaintenanceApi(VTSMaintenanceFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/maintenance/work-package/process")
    public String routeWorkPackage(String caseId, long units) {
        return facade.handleWorkPackage(caseId, units);
    }

    @Route(method = "POST", path = "/maintenance/defect-report/process")
    public String routeDefectReport(String caseId, long units) {
        return facade.handleDefectReport(caseId, units);
    }

    @Route(method = "POST", path = "/maintenance/component-fit/process")
    public String routeComponentFit(String caseId, long units) {
        return facade.handleComponentFit(caseId, units);
    }

    @Route(method = "POST", path = "/maintenance/engine-run/process")
    public String routeEngineRun(String caseId, long units) {
        return facade.handleEngineRun(caseId, units);
    }

    @Route(method = "POST", path = "/maintenance/airworthiness-check/process")
    public String routeAirworthinessCheck(String caseId, long units) {
        return facade.handleAirworthinessCheck(caseId, units);
    }

    @Route(method = "POST", path = "/maintenance/hangar-slot/process")
    public String routeHangarSlot(String caseId, long units) {
        return facade.handleHangarSlot(caseId, units);
    }
}
