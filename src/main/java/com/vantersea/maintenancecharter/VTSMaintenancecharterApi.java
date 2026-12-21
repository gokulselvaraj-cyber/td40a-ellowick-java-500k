package com.vantersea.maintenancecharter;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the maintenancecharter package. */
public final class VTSMaintenancecharterApi {
    private final VTSMaintenancecharterFacade facade;

    public VTSMaintenancecharterApi(VTSMaintenancecharterFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/maintenancecharter/charter-work-package/process")
    public String routeCharterWorkPackage(String caseId, long units) {
        return facade.handleCharterWorkPackage(caseId, units);
    }

    @Route(method = "POST", path = "/maintenancecharter/charter-defect-report/process")
    public String routeCharterDefectReport(String caseId, long units) {
        return facade.handleCharterDefectReport(caseId, units);
    }

    @Route(method = "POST", path = "/maintenancecharter/charter-component-fit/process")
    public String routeCharterComponentFit(String caseId, long units) {
        return facade.handleCharterComponentFit(caseId, units);
    }

    @Route(method = "POST", path = "/maintenancecharter/charter-engine-run/process")
    public String routeCharterEngineRun(String caseId, long units) {
        return facade.handleCharterEngineRun(caseId, units);
    }

    @Route(method = "POST", path = "/maintenancecharter/charter-airworthiness-check/process")
    public String routeCharterAirworthinessCheck(String caseId, long units) {
        return facade.handleCharterAirworthinessCheck(caseId, units);
    }

    @Route(method = "POST", path = "/maintenancecharter/charter-hangar-slot/process")
    public String routeCharterHangarSlot(String caseId, long units) {
        return facade.handleCharterHangarSlot(caseId, units);
    }
}
