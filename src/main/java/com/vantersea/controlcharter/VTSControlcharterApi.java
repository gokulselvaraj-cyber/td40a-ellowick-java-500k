package com.vantersea.controlcharter;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the controlcharter package. */
public final class VTSControlcharterApi {
    private final VTSControlcharterFacade facade;

    public VTSControlcharterApi(VTSControlcharterFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/controlcharter/charter-flight-plan/process")
    public String routeCharterFlightPlan(String caseId, long units) {
        return facade.handleCharterFlightPlan(caseId, units);
    }

    @Route(method = "POST", path = "/controlcharter/charter-weather-brief/process")
    public String routeCharterWeatherBrief(String caseId, long units) {
        return facade.handleCharterWeatherBrief(caseId, units);
    }

    @Route(method = "POST", path = "/controlcharter/charter-airspace-notice/process")
    public String routeCharterAirspaceNotice(String caseId, long units) {
        return facade.handleCharterAirspaceNotice(caseId, units);
    }

    @Route(method = "POST", path = "/controlcharter/charter-diversion-case/process")
    public String routeCharterDiversionCase(String caseId, long units) {
        return facade.handleCharterDiversionCase(caseId, units);
    }

    @Route(method = "POST", path = "/controlcharter/charter-slot-swap/process")
    public String routeCharterSlotSwap(String caseId, long units) {
        return facade.handleCharterSlotSwap(caseId, units);
    }

    @Route(method = "POST", path = "/controlcharter/charter-duty-log/process")
    public String routeCharterDutyLog(String caseId, long units) {
        return facade.handleCharterDutyLog(caseId, units);
    }
}
