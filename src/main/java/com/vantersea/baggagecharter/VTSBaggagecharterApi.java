package com.vantersea.baggagecharter;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the baggagecharter package. */
public final class VTSBaggagecharterApi {
    private final VTSBaggagecharterFacade facade;

    public VTSBaggagecharterApi(VTSBaggagecharterFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/baggagecharter/charter-baggage-item/process")
    public String routeCharterBaggageItem(String caseId, long units) {
        return facade.handleCharterBaggageItem(caseId, units);
    }

    @Route(method = "POST", path = "/baggagecharter/charter-claim-ticket/process")
    public String routeCharterClaimTicket(String caseId, long units) {
        return facade.handleCharterClaimTicket(caseId, units);
    }

    @Route(method = "POST", path = "/baggagecharter/charter-container/process")
    public String routeCharterContainer(String caseId, long units) {
        return facade.handleCharterContainer(caseId, units);
    }

    @Route(method = "POST", path = "/baggagecharter/charter-transfer-bag/process")
    public String routeCharterTransferBag(String caseId, long units) {
        return facade.handleCharterTransferBag(caseId, units);
    }

    @Route(method = "POST", path = "/baggagecharter/charter-lost-report/process")
    public String routeCharterLostReport(String caseId, long units) {
        return facade.handleCharterLostReport(caseId, units);
    }

    @Route(method = "POST", path = "/baggagecharter/charter-screening-scan/process")
    public String routeCharterScreeningScan(String caseId, long units) {
        return facade.handleCharterScreeningScan(caseId, units);
    }
}
