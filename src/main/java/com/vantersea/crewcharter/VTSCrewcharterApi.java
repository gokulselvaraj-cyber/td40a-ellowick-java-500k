package com.vantersea.crewcharter;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the crewcharter package. */
public final class VTSCrewcharterApi {
    private final VTSCrewcharterFacade facade;

    public VTSCrewcharterApi(VTSCrewcharterFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/crewcharter/charter-crew-pairing/process")
    public String routeCharterCrewPairing(String caseId, long units) {
        return facade.handleCharterCrewPairing(caseId, units);
    }

    @Route(method = "POST", path = "/crewcharter/charter-crew-member/process")
    public String routeCharterCrewMember(String caseId, long units) {
        return facade.handleCharterCrewMember(caseId, units);
    }

    @Route(method = "POST", path = "/crewcharter/charter-duty-roster/process")
    public String routeCharterDutyRoster(String caseId, long units) {
        return facade.handleCharterDutyRoster(caseId, units);
    }

    @Route(method = "POST", path = "/crewcharter/charter-training-record/process")
    public String routeCharterTrainingRecord(String caseId, long units) {
        return facade.handleCharterTrainingRecord(caseId, units);
    }

    @Route(method = "POST", path = "/crewcharter/charter-rest-period/process")
    public String routeCharterRestPeriod(String caseId, long units) {
        return facade.handleCharterRestPeriod(caseId, units);
    }

    @Route(method = "POST", path = "/crewcharter/charter-crew-swap/process")
    public String routeCharterCrewSwap(String caseId, long units) {
        return facade.handleCharterCrewSwap(caseId, units);
    }
}
