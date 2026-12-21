package com.vantersea.baggagecargo;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the baggagecargo package. */
public final class VTSBaggagecargoApi {
    private final VTSBaggagecargoFacade facade;

    public VTSBaggagecargoApi(VTSBaggagecargoFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/baggagecargo/cargo-baggage-item/process")
    public String routeCargoBaggageItem(String caseId, long units) {
        return facade.handleCargoBaggageItem(caseId, units);
    }

    @Route(method = "POST", path = "/baggagecargo/cargo-claim-ticket/process")
    public String routeCargoClaimTicket(String caseId, long units) {
        return facade.handleCargoClaimTicket(caseId, units);
    }

    @Route(method = "POST", path = "/baggagecargo/cargo-container/process")
    public String routeCargoContainer(String caseId, long units) {
        return facade.handleCargoContainer(caseId, units);
    }

    @Route(method = "POST", path = "/baggagecargo/cargo-transfer-bag/process")
    public String routeCargoTransferBag(String caseId, long units) {
        return facade.handleCargoTransferBag(caseId, units);
    }

    @Route(method = "POST", path = "/baggagecargo/cargo-lost-report/process")
    public String routeCargoLostReport(String caseId, long units) {
        return facade.handleCargoLostReport(caseId, units);
    }

    @Route(method = "POST", path = "/baggagecargo/cargo-screening-scan/process")
    public String routeCargoScreeningScan(String caseId, long units) {
        return facade.handleCargoScreeningScan(caseId, units);
    }
}
