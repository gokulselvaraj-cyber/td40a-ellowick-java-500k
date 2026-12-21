package com.vantersea.crew;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the crew package. */
public final class VTSCrewApi {
    private final VTSCrewFacade facade;

    public VTSCrewApi(VTSCrewFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/crew/crew-pairing/process")
    public String routeCrewPairing(String caseId, long units) {
        return facade.handleCrewPairing(caseId, units);
    }

    @Route(method = "POST", path = "/crew/crew-member/process")
    public String routeCrewMember(String caseId, long units) {
        return facade.handleCrewMember(caseId, units);
    }

    @Route(method = "POST", path = "/crew/duty-roster/process")
    public String routeDutyRoster(String caseId, long units) {
        return facade.handleDutyRoster(caseId, units);
    }

    @Route(method = "POST", path = "/crew/training-record/process")
    public String routeTrainingRecord(String caseId, long units) {
        return facade.handleTrainingRecord(caseId, units);
    }

    @Route(method = "POST", path = "/crew/rest-period/process")
    public String routeRestPeriod(String caseId, long units) {
        return facade.handleRestPeriod(caseId, units);
    }

    @Route(method = "POST", path = "/crew/crew-swap/process")
    public String routeCrewSwap(String caseId, long units) {
        return facade.handleCrewSwap(caseId, units);
    }
}
