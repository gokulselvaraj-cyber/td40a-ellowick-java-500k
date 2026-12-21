package com.vantersea.ticketingcargo;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the ticketingcargo package. */
public final class VTSTicketingcargoApi {
    private final VTSTicketingcargoFacade facade;

    public VTSTicketingcargoApi(VTSTicketingcargoFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/ticketingcargo/cargo-booking/process")
    public String routeCargoBooking(String caseId, long units) {
        return facade.handleCargoBooking(caseId, units);
    }

    @Route(method = "POST", path = "/ticketingcargo/cargo-fare-quote/process")
    public String routeCargoFareQuote(String caseId, long units) {
        return facade.handleCargoFareQuote(caseId, units);
    }

    @Route(method = "POST", path = "/ticketingcargo/cargo-e-ticket/process")
    public String routeCargoETicket(String caseId, long units) {
        return facade.handleCargoETicket(caseId, units);
    }

    @Route(method = "POST", path = "/ticketingcargo/cargo-seat-map/process")
    public String routeCargoSeatMap(String caseId, long units) {
        return facade.handleCargoSeatMap(caseId, units);
    }

    @Route(method = "POST", path = "/ticketingcargo/cargo-ancillary-sale/process")
    public String routeCargoAncillarySale(String caseId, long units) {
        return facade.handleCargoAncillarySale(caseId, units);
    }

    @Route(method = "POST", path = "/ticketingcargo/cargo-group-contract/process")
    public String routeCargoGroupContract(String caseId, long units) {
        return facade.handleCargoGroupContract(caseId, units);
    }
}
