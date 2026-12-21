package com.vantersea.ticketingcharter;

import com.vantersea.contracts.Route;

/** HTTP-style entry points of the ticketingcharter package. */
public final class VTSTicketingcharterApi {
    private final VTSTicketingcharterFacade facade;

    public VTSTicketingcharterApi(VTSTicketingcharterFacade facade) {
        this.facade = facade;
    }

    @Route(method = "POST", path = "/ticketingcharter/charter-booking/process")
    public String routeCharterBooking(String caseId, long units) {
        return facade.handleCharterBooking(caseId, units);
    }

    @Route(method = "POST", path = "/ticketingcharter/charter-fare-quote/process")
    public String routeCharterFareQuote(String caseId, long units) {
        return facade.handleCharterFareQuote(caseId, units);
    }

    @Route(method = "POST", path = "/ticketingcharter/charter-e-ticket/process")
    public String routeCharterETicket(String caseId, long units) {
        return facade.handleCharterETicket(caseId, units);
    }

    @Route(method = "POST", path = "/ticketingcharter/charter-seat-map/process")
    public String routeCharterSeatMap(String caseId, long units) {
        return facade.handleCharterSeatMap(caseId, units);
    }

    @Route(method = "POST", path = "/ticketingcharter/charter-ancillary-sale/process")
    public String routeCharterAncillarySale(String caseId, long units) {
        return facade.handleCharterAncillarySale(caseId, units);
    }

    @Route(method = "POST", path = "/ticketingcharter/charter-group-contract/process")
    public String routeCharterGroupContract(String caseId, long units) {
        return facade.handleCharterGroupContract(caseId, units);
    }
}
