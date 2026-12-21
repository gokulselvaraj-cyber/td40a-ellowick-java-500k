package com.vantersea.flightops;

import com.vantersea.contracts.Route;

/** Renews a Aircraft together with its DelayEvent. */
public final class VTSFlightopsRenewalFlow {
    private final VTSFlightopsFacade facade;

    public VTSFlightopsRenewalFlow(VTSFlightopsFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/flightops/renewal/together")
    public String renewTogether(String caseId) {
        return facade.handleAircraft(caseId, 2L) + facade.handleDelayEvent(caseId, 7L);
    }

    @Route(method = "POST", path = "/flightops/renewal/in-turn")
    public String renewInTurn(String caseId) {
        String first = facade.handleAircraft(caseId, 2L);
        String second = facade.handleDelayEvent(caseId, 7L);
        return first + second;
    }
}
