package com.vantersea.ticketing;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the ticketing package. */
public final class VTSTicketingApi {
    private final VTSTicketingFacade facade;

    public VTSTicketingApi(VTSTicketingFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/ticketing/booking/process")
    public String routeBooking(String caseId, long units) {
        return facade.handleBooking(caseId, units);
    }

    @Route(method = "POST", path = "/ticketing/fare-quote/process")
    public String routeFareQuote(String caseId, long units) {
        return facade.handleFareQuote(caseId, units);
    }

    @Route(method = "POST", path = "/ticketing/e-ticket/process")
    public String routeETicket(String caseId, long units) {
        return facade.handleETicket(caseId, units);
    }

    @Route(method = "POST", path = "/ticketing/seat-map/process")
    public String routeSeatMap(String caseId, long units) {
        return facade.handleSeatMap(caseId, units);
    }

    @Route(method = "POST", path = "/ticketing/ancillary-sale/process")
    public String routeAncillarySale(String caseId, long units) {
        return facade.handleAncillarySale(caseId, units);
    }

    @Route(method = "POST", path = "/ticketing/group-contract/process")
    public String routeGroupContract(String caseId, long units) {
        return facade.handleGroupContract(caseId, units);
    }
}
