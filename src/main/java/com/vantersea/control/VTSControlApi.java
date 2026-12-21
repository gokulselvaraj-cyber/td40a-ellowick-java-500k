package com.vantersea.control;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the control package. */
public final class VTSControlApi {
    private final VTSControlFacade facade;

    public VTSControlApi(VTSControlFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/control/flight-plan/process")
    public String routeFlightPlan(String caseId, long units) {
        return facade.handleFlightPlan(caseId, units);
    }

    @Route(method = "POST", path = "/control/weather-brief/process")
    public String routeWeatherBrief(String caseId, long units) {
        return facade.handleWeatherBrief(caseId, units);
    }

    @Route(method = "POST", path = "/control/airspace-notice/process")
    public String routeAirspaceNotice(String caseId, long units) {
        return facade.handleAirspaceNotice(caseId, units);
    }

    @Route(method = "POST", path = "/control/diversion-case/process")
    public String routeDiversionCase(String caseId, long units) {
        return facade.handleDiversionCase(caseId, units);
    }

    @Route(method = "POST", path = "/control/slot-swap/process")
    public String routeSlotSwap(String caseId, long units) {
        return facade.handleSlotSwap(caseId, units);
    }

    @Route(method = "POST", path = "/control/duty-log/process")
    public String routeDutyLog(String caseId, long units) {
        return facade.handleDutyLog(caseId, units);
    }
}
