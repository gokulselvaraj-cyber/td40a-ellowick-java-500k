package com.vantersea.crewcargo;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the crewcargo package. */
public final class VTSCrewcargoApi {
    private final VTSCrewcargoFacade facade;

    public VTSCrewcargoApi(VTSCrewcargoFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/crewcargo/cargo-crew-pairing/process")
    public String routeCargoCrewPairing(String caseId, long units) {
        return facade.handleCargoCrewPairing(caseId, units);
    }

    @Route(method = "POST", path = "/crewcargo/cargo-crew-member/process")
    public String routeCargoCrewMember(String caseId, long units) {
        return facade.handleCargoCrewMember(caseId, units);
    }

    @Route(method = "POST", path = "/crewcargo/cargo-duty-roster/process")
    public String routeCargoDutyRoster(String caseId, long units) {
        return facade.handleCargoDutyRoster(caseId, units);
    }

    @Route(method = "POST", path = "/crewcargo/cargo-training-record/process")
    public String routeCargoTrainingRecord(String caseId, long units) {
        return facade.handleCargoTrainingRecord(caseId, units);
    }

    @Route(method = "POST", path = "/crewcargo/cargo-rest-period/process")
    public String routeCargoRestPeriod(String caseId, long units) {
        return facade.handleCargoRestPeriod(caseId, units);
    }

    @Route(method = "POST", path = "/crewcargo/cargo-crew-swap/process")
    public String routeCargoCrewSwap(String caseId, long units) {
        return facade.handleCargoCrewSwap(caseId, units);
    }
}
