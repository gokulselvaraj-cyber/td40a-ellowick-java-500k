package com.vantersea.baggage;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the baggage package. */
public final class VTSBaggageApi {
    private final VTSBaggageFacade facade;

    public VTSBaggageApi(VTSBaggageFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/baggage/baggage-item/process")
    public String routeBaggageItem(String caseId, long units) {
        return facade.handleBaggageItem(caseId, units);
    }

    @Route(method = "POST", path = "/baggage/claim-ticket/process")
    public String routeClaimTicket(String caseId, long units) {
        return facade.handleClaimTicket(caseId, units);
    }

    @Route(method = "POST", path = "/baggage/container/process")
    public String routeContainer(String caseId, long units) {
        return facade.handleContainer(caseId, units);
    }

    @Route(method = "POST", path = "/baggage/transfer-bag/process")
    public String routeTransferBag(String caseId, long units) {
        return facade.handleTransferBag(caseId, units);
    }

    @Route(method = "POST", path = "/baggage/lost-report/process")
    public String routeLostReport(String caseId, long units) {
        return facade.handleLostReport(caseId, units);
    }

    @Route(method = "POST", path = "/baggage/screening-scan/process")
    public String routeScreeningScan(String caseId, long units) {
        return facade.handleScreeningScan(caseId, units);
    }
}
