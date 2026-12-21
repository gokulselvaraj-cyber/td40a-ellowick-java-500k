package com.vantersea.maintenancecargo;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the maintenancecargo package. */
public final class VTSMaintenancecargoApi {
    private final VTSMaintenancecargoFacade facade;

    public VTSMaintenancecargoApi(VTSMaintenancecargoFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/maintenancecargo/cargo-work-package/process")
    public String routeCargoWorkPackage(String caseId, long units) {
        return facade.handleCargoWorkPackage(caseId, units);
    }

    @Route(method = "POST", path = "/maintenancecargo/cargo-defect-report/process")
    public String routeCargoDefectReport(String caseId, long units) {
        return facade.handleCargoDefectReport(caseId, units);
    }

    @Route(method = "POST", path = "/maintenancecargo/cargo-component-fit/process")
    public String routeCargoComponentFit(String caseId, long units) {
        return facade.handleCargoComponentFit(caseId, units);
    }

    @Route(method = "POST", path = "/maintenancecargo/cargo-engine-run/process")
    public String routeCargoEngineRun(String caseId, long units) {
        return facade.handleCargoEngineRun(caseId, units);
    }

    @Route(method = "POST", path = "/maintenancecargo/cargo-airworthiness-check/process")
    public String routeCargoAirworthinessCheck(String caseId, long units) {
        return facade.handleCargoAirworthinessCheck(caseId, units);
    }

    @Route(method = "POST", path = "/maintenancecargo/cargo-hangar-slot/process")
    public String routeCargoHangarSlot(String caseId, long units) {
        return facade.handleCargoHangarSlot(caseId, units);
    }
}
