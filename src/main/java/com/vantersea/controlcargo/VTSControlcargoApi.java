package com.vantersea.controlcargo;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the controlcargo package. */
public final class VTSControlcargoApi {
    private final VTSControlcargoFacade facade;

    public VTSControlcargoApi(VTSControlcargoFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/controlcargo/cargo-flight-plan/process")
    public String routeCargoFlightPlan(String caseId, long units) {
        return facade.handleCargoFlightPlan(caseId, units);
    }

    @Route(method = "POST", path = "/controlcargo/cargo-weather-brief/process")
    public String routeCargoWeatherBrief(String caseId, long units) {
        return facade.handleCargoWeatherBrief(caseId, units);
    }

    @Route(method = "POST", path = "/controlcargo/cargo-airspace-notice/process")
    public String routeCargoAirspaceNotice(String caseId, long units) {
        return facade.handleCargoAirspaceNotice(caseId, units);
    }

    @Route(method = "POST", path = "/controlcargo/cargo-diversion-case/process")
    public String routeCargoDiversionCase(String caseId, long units) {
        return facade.handleCargoDiversionCase(caseId, units);
    }

    @Route(method = "POST", path = "/controlcargo/cargo-slot-swap/process")
    public String routeCargoSlotSwap(String caseId, long units) {
        return facade.handleCargoSlotSwap(caseId, units);
    }

    @Route(method = "POST", path = "/controlcargo/cargo-duty-log/process")
    public String routeCargoDutyLog(String caseId, long units) {
        return facade.handleCargoDutyLog(caseId, units);
    }
}
